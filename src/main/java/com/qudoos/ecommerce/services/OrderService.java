package com.qudoos.ecommerce.services;
import com.qudoos.ecommerce.repositories.OrderItemRepository;
import com.qudoos.ecommerce.repositories.OrderRepository;

import com.qudoos.ecommerce.repositories.ProductRepository;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.dtos.CreateOrderReqDto;
import com.qudoos.ecommerce.dtos.OrderItemResReqDto;
import com.qudoos.ecommerce.dtos.OrderResReqDto;
import com.qudoos.ecommerce.entities.AddressEntity;
import com.qudoos.ecommerce.entities.CartEntity;
import com.qudoos.ecommerce.entities.CartItemEntity;
import com.qudoos.ecommerce.entities.OrderEntity;
import com.qudoos.ecommerce.entities.OrderItemEntity;
import com.qudoos.ecommerce.entities.OrderStatusEnum;
import com.qudoos.ecommerce.entities.ProductEntity;
import com.qudoos.ecommerce.repositories.AddressRepository;
import com.qudoos.ecommerce.repositories.CartItemRepository;

import jakarta.transaction.Transactional;

@Service
public class OrderService {
    private final ProductRepository productRepository;
    private final OrderItemRepository orderItemRepository;
    private final CartService cartService;
    private final AddressRepository addressRepository;
    private final CartItemRepository cartItemRepository;
    private final OrderRepository orderRepository;
    private final CouponService couponService; 

    public OrderService(CartService cartService,AddressRepository addressRepository,CartItemRepository cartItemRepository, OrderRepository orderRepository, OrderItemRepository orderItemRepository, ProductRepository productRepository,CouponService couponService){
        this.cartService=cartService;
        this.addressRepository=addressRepository;
        this.cartItemRepository=cartItemRepository;
        this.orderRepository=orderRepository;
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.couponService=couponService;
    }

    @Transactional
    public OrderResReqDto placeOrder(CreateOrderReqDto createOrderReqDto)throws Exception{

        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        CartEntity cartEntity=cartService.getOrCreate();
        List<CartItemEntity> existingCartItems=cartItemRepository.findByCartId(cartEntity.getId());
        if(existingCartItems.isEmpty()){
            throw new Exception("Cart is Empty");
        }
        Optional<AddressEntity> address=addressRepository.findByIdAndUserEmail(createOrderReqDto.getAddressId(),email);
        if(address.isEmpty()){
            throw new Exception("Address cannot Exists");
        }
        for(CartItemEntity item:existingCartItems){
            if(item.getQuantity()>item.getProduct().getStock()){
                throw new Exception("Only "+item.getProduct().getStock()+" available units for"+ item.getProduct().getName());
            }
        }Double totalAmount = existingCartItems.stream()
        .mapToDouble(item -> item.getProduct().getPrice() * item.getQuantity())
        .sum();

        if (createOrderReqDto.getCouponCode() != null && !createOrderReqDto.getCouponCode().isBlank()) {
       Double discountPercentage = couponService.validateAndGetDiscount(createOrderReqDto.getCouponCode());
       totalAmount = totalAmount - (totalAmount * discountPercentage / 100);
    }
        OrderEntity orderEntity=new OrderEntity();
        orderEntity.setUser(cartEntity.getUser());
        orderEntity.setAddress(address.get());
        orderEntity.setTotalAmount(totalAmount);
        orderEntity.setStatus(OrderStatusEnum.PENDING);
        orderEntity=orderRepository.save(orderEntity);

        for(CartItemEntity item : existingCartItems){
            OrderItemEntity orderItemEntity = new OrderItemEntity();
            ProductEntity productEntity=item.getProduct();
            orderItemEntity.setOrder(orderEntity);
            orderItemEntity.setProduct(productEntity);
            orderItemEntity.setProductName(productEntity.getName());
            orderItemEntity.setPrice(productEntity.getPrice());
            orderItemEntity.setQuantity(item.getQuantity());
            orderItemRepository.save(orderItemEntity);

            productEntity.setStock(productEntity.getStock()-item.getQuantity());
            productRepository.save(productEntity);
        }
        cartItemRepository.deleteAll(existingCartItems);
        return response(orderEntity);
    }

     @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public OrderResReqDto getbyOrderId(Long id)throws Exception{
        Optional<OrderEntity> existingOrder=orderRepository.findById(id);
        if(!(existingOrder.isPresent())){
            throw new Exception("Order Cannot Exists");    
        }
        return response(existingOrder.get());
    }

    public List<OrderResReqDto> getAll()throws Exception{
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        List<OrderEntity> existingOrdr=orderRepository.findByUserEmail(email);
        return existingOrdr.stream().map(this::response).collect(Collectors.toList());
    }

    private OrderResReqDto response(OrderEntity orderEntity){
        List<OrderItemEntity> existingItems=orderItemRepository.findByOrderId(orderEntity.getId());
        List<OrderItemResReqDto> itemDto=existingItems.stream().map(item->{
            OrderItemResReqDto orderItemResReqDto=new OrderItemResReqDto();
            orderItemResReqDto.setId(item.getId());
            orderItemResReqDto.setProductId(item.getProduct().getId());
            orderItemResReqDto.setProductName(item.getProductName());
            orderItemResReqDto.setPrice(item.getPrice());
            orderItemResReqDto.setQuantity(item.getQuantity());
            orderItemResReqDto.setSubTotal(item.getPrice()*item.getQuantity());
            return orderItemResReqDto;
        }).collect(Collectors.toList());
        OrderResReqDto order=new OrderResReqDto();
        order.setId(orderEntity.getId());
        order.setUserId(orderEntity.getUser().getId());
        order.setAddressId(orderEntity.getAddress().getId());
        order.setStatus(orderEntity.getStatus().name());
        order.setTotalAmount(orderEntity.getTotalAmount());
        order.setItems(itemDto);
        order.setOrderDate(orderEntity.getCreatedAt());
        return order;
    }
}
