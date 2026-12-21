package com.qudoos.ecommerce.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qudoos.ecommerce.dtos.CreatePaymentReqDto;
import com.qudoos.ecommerce.dtos.PaymentResReqDto;
import com.qudoos.ecommerce.dtos.UpdatePaymentStatusReqDto;
import com.qudoos.ecommerce.services.PaymentService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/api/payment")
public class PaymentController {
    private final PaymentService paymentService;
    public PaymentController(PaymentService paymentService){
        this.paymentService=paymentService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreatePaymentReqDto createPaymentReqDto)throws Exception{
        PaymentResReqDto savePayment=paymentService.create(createPaymentReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Payment Initiated",savePayment);
        return ResponseEntity.ok(apiResponse);
    }
    
    @GetMapping("/order")
    public ResponseEntity<ApiResponse> getByOrderId(@RequestParam("id") Long orderId) throws Exception {
        PaymentResReqDto payment = paymentService.getOrderById(orderId);
        ApiResponse apiResponse=new ApiResponse(true,"Payment for this order",payment);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/status")
    public ResponseEntity<ApiResponse> updateStatus(@Valid @RequestBody UpdatePaymentStatusReqDto updatePaymentStatusReqDto) throws Exception {
        PaymentResReqDto payment = paymentService.updateStatus(updatePaymentStatusReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Payment Status Updated",payment);
        return ResponseEntity.ok(apiResponse); 
       }    
}
