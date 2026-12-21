package com.qudoos.ecommerce.services;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.dtos.CartItemResReqDto;
import com.qudoos.ecommerce.dtos.CartResReqDto;
import com.qudoos.ecommerce.dtos.CreateCartItemReqDto;
import com.qudoos.ecommerce.dtos.UpdateCartItemReqDto;
import com.qudoos.ecommerce.entities.CartEntity;
import com.qudoos.ecommerce.entities.CartItemEntity;
import com.qudoos.ecommerce.entities.ProductEntity;
import com.qudoos.ecommerce.repositories.CartItemRepository;
import com.qudoos.ecommerce.repositories.ProductRepository;

import jakarta.transaction.Transactional;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class CartItemService {
    private final CartItemRepository cartItemRepository;
    private final CartService cartService;
    private final ProductRepository productRepository;

    public CartItemService(CartItemRepository cartItemRepository,CartService cartService,ProductRepository productRepository){
        this.cartItemRepository=cartItemRepository;
        this.cartService = cartService;
        this.productRepository=productRepository;
    }

    private String getCurrentUserEmail() {
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
    return authentication.getName();
}

    @Transactional
    public CartItemResReqDto addToCart(CreateCartItemReqDto createCartItemReqDto)throws Exception{
        CartEntity cartEntity=cartService.getOrCreate();
        Optional<ProductEntity> productEntity=productRepository.findById(createCartItemReqDto.getProductId());
        if(productEntity.isEmpty()){
            throw new Exception("Product Cannot Exists");
        }
        Optional<CartItemEntity> existingCartItem = cartItemRepository.findByCartIdAndProductId(cartEntity.getId(),productEntity.get().getId());
        
        int requestQuantity=createCartItemReqDto.getQuantity();
        int currentQuantity=existingCartItem.map(CartItemEntity::getQuantity).orElse(0);
        int totalQuantity=requestQuantity+currentQuantity;

        if(totalQuantity>productEntity.get().getStock()){
            throw new Exception("Only " + productEntity.get().getStock() + " units available in stock");
    
        }
        CartItemEntity cartItemEntity;
        if(existingCartItem.isPresent()){
            cartItemEntity=existingCartItem.get();
            cartItemEntity.setQuantity(cartItemEntity.getQuantity()+createCartItemReqDto.getQuantity());            
        }
        else{
            cartItemEntity=new CartItemEntity();
            cartItemEntity.setCart(cartEntity);
            cartItemEntity.setProduct(productEntity.get());
            cartItemEntity.setQuantity(createCartItemReqDto.getQuantity());
        }
        cartItemEntity=cartItemRepository.save(cartItemEntity);
        return response(cartItemEntity);
    }

    public CartResReqDto getCart()throws Exception{
        CartEntity cart=cartService.getOrCreate();
        List<CartItemEntity> existingCartItems=cartItemRepository.findByCartId(cart.getId());
        List<CartItemResReqDto> cartItems=existingCartItems.stream().map(this::response).collect(Collectors.toList());
        double subTotal=cartItems.stream().mapToDouble(CartItemResReqDto::getSubTotal).sum();

        CartResReqDto cartResReqDto=new CartResReqDto();
        cartResReqDto.setId(cart.getId());
        cartResReqDto.setUserId(cart.getUser().getId());
        cartResReqDto.setItems(cartItems);
        cartResReqDto.setSubTotal(subTotal);
        return cartResReqDto;
    }

    @Transactional
    public CartItemResReqDto update(UpdateCartItemReqDto updateCartItemReqDto) throws Exception{
        Optional<CartItemEntity> existingCartItem=cartItemRepository.findByIdAndCartUserEmail(updateCartItemReqDto.getId(),getCurrentUserEmail());
        if(existingCartItem.isEmpty()){
            throw new Exception("CartItem Cannot Exists");
        }
        else{
            ProductEntity productEntity = existingCartItem.get().getProduct();
            int requestedQuantity = updateCartItemReqDto.getQuantity();
            if (requestedQuantity > productEntity.getStock()) {
                throw new Exception("Only " + productEntity.getStock() + " units available in stock");
            }
            CartItemEntity cartItemEntity=existingCartItem.get();
            cartItemEntity.setQuantity(updateCartItemReqDto.getQuantity());
            cartItemEntity=cartItemRepository.save(cartItemEntity);
            return response(cartItemEntity);
        }
    }
    
    public void delete(Long id)throws Exception{
        Optional<CartItemEntity> existingCartItem=cartItemRepository.findByIdAndCartUserEmail(id,getCurrentUserEmail());
        if(existingCartItem.isEmpty()){
            throw new Exception("Cart Item Cannot Exists");
        }
        else{
            cartItemRepository.delete(existingCartItem.get());
        }
    }
    
    private CartItemResReqDto response(CartItemEntity cartItemEntity){
        CartItemResReqDto cartItemResReqDto=new CartItemResReqDto();
        cartItemResReqDto.setId(cartItemEntity.getId());
        cartItemResReqDto.setProductId(cartItemEntity.getProduct().getId());
        cartItemResReqDto.setProductName(cartItemEntity.getProduct().getName());
        cartItemResReqDto.setProductQuantity(cartItemEntity.getQuantity());
        cartItemResReqDto.setSubTotal(cartItemEntity.getProduct().getPrice()*cartItemEntity.getQuantity());
        return cartItemResReqDto;
    }
}