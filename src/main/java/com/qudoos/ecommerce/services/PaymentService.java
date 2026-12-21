package com.qudoos.ecommerce.services;

import com.qudoos.ecommerce.advices.globalExceptionHandler;
import com.qudoos.ecommerce.repositories.CartRepository;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.dtos.CreatePaymentReqDto;
import com.qudoos.ecommerce.dtos.PaymentResReqDto;
import com.qudoos.ecommerce.dtos.UpdatePaymentStatusReqDto;
import com.qudoos.ecommerce.entities.OrderEntity;
import com.qudoos.ecommerce.entities.OrderStatusEnum;
import com.qudoos.ecommerce.entities.PaymentEntity;
import com.qudoos.ecommerce.entities.PaymentMethodEnum;
import com.qudoos.ecommerce.entities.PaymentStatusEnum;
import com.qudoos.ecommerce.repositories.OrderRepository;
import com.qudoos.ecommerce.repositories.PaymentRepository;

import jakarta.transaction.Transactional;

import java.time.LocalDateTime;
import java.util.Optional;

@Service
public class PaymentService {
    private final globalExceptionHandler globalExceptionHandler;
    private final PaymentRepository paymentRepository;
    private final OrderRepository orderRepository;
    public PaymentService(PaymentRepository paymentRepository,OrderRepository orderRepository, CartRepository cartRepository, globalExceptionHandler globalExceptionHandler) {
        this.paymentRepository = paymentRepository;
        this.orderRepository=orderRepository;
        this.globalExceptionHandler = globalExceptionHandler;
    }

    @Transactional
    public PaymentResReqDto create(CreatePaymentReqDto createPaymentReqDto)throws Exception{

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<OrderEntity> existingOrder = orderRepository.findByIdAndUserEmail(createPaymentReqDto.getOrderId(), email);
        if(existingOrder.isEmpty()){
            throw new Exception("Oder not exists");
        }
        Optional<PaymentEntity> existingPayment=paymentRepository.findByOrderId(existingOrder.get().getId());
        if(existingPayment.isPresent()){
            throw new Exception("Payment already exists for this order");
        }

        PaymentMethodEnum method;
        try{
            method=PaymentMethodEnum.valueOf(createPaymentReqDto.getMethod().toUpperCase());
        }
        catch(IllegalArgumentException ex){
            throw new Exception("Invalid payment status "+createPaymentReqDto.getMethod());
        }

        PaymentEntity paymentEntity=new PaymentEntity();
        paymentEntity.setOrder(existingOrder.get());
        paymentEntity.setAmount(existingOrder.get().getTotalAmount());
        paymentEntity.setMethod(method);
        paymentEntity.setStatus(PaymentStatusEnum.PENDING);
        paymentEntity=paymentRepository.save(paymentEntity);
        return response(paymentEntity);
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public PaymentResReqDto getOrderById(Long orderId)throws Exception{
        String email = SecurityContextHolder.getContext().getAuthentication().getName();

        Optional<PaymentEntity> existingPayment = paymentRepository.findByOrderIdAndOrderUserEmail(orderId, email);
        if(existingPayment.isEmpty()){
            throw new Exception("Payment not exists against this order");
        }
        return response(existingPayment.get());
    }
   
    @Transactional
    public PaymentResReqDto updateStatus(UpdatePaymentStatusReqDto updatePaymentStatusReqDto)throws Exception{
        Optional<PaymentEntity> existingPayment=paymentRepository.findById(updatePaymentStatusReqDto.getId());
        if(existingPayment.isEmpty()){
            throw new Exception("Payment not Exists");
        }

        PaymentStatusEnum status;
        try{
            status=PaymentStatusEnum.valueOf(updatePaymentStatusReqDto.getStatus().toUpperCase());
        }
        catch(IllegalArgumentException ex){
            throw new Exception("Invalid payment status: " + updatePaymentStatusReqDto.getStatus());
        }
        existingPayment.get().setStatus(status);

        if(status==PaymentStatusEnum.PAID){
            existingPayment.get().setPaidAt(LocalDateTime.now());
        }

        OrderEntity orderEntity=existingPayment.get().getOrder();
        orderEntity.setStatus(OrderStatusEnum.CONFIRMED);
        orderRepository.save(orderEntity);

        PaymentEntity updated=paymentRepository.save(existingPayment.get());
        return response(updated);
    }

    private PaymentResReqDto response(PaymentEntity paymentEntity){
        PaymentResReqDto paymentResReqDto=new PaymentResReqDto();
        paymentResReqDto.setId(paymentEntity.getId());
        paymentResReqDto.setOrderId(paymentEntity.getOrder().getId());
        paymentResReqDto.setAmount(paymentEntity.getAmount());
        paymentResReqDto.setMethod(paymentEntity.getMethod().name());
        paymentResReqDto.setStatus(paymentEntity.getStatus().name());
        paymentResReqDto.setPaidAt(paymentEntity.getPaidAt());
        paymentResReqDto.setCreatedAt(paymentEntity.getCreatedAt());
        return paymentResReqDto;
    }
}