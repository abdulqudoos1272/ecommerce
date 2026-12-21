package com.qudoos.ecommerce.controllers;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qudoos.ecommerce.dtos.CreateOrderReqDto;
import com.qudoos.ecommerce.dtos.OrderResReqDto;
import com.qudoos.ecommerce.services.OrderService;
import com.qudoos.ecommerce.utils.ApiResponse;
import jakarta.validation.Valid;
import jakarta.websocket.server.PathParam;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/order")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService){
        this.orderService=orderService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> placeOrder(@Valid @RequestBody CreateOrderReqDto createOrderReqDto)throws Exception{
        OrderResReqDto orderResReqDto=orderService.placeOrder(createOrderReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Order Placed Successfully",orderResReqDto);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getOrderById(@PathParam("is") Long id)throws Exception{
        OrderResReqDto order=orderService.getbyOrderId(id);
        ApiResponse apiResponse=new ApiResponse(true,"Order against this id",order);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll()throws Exception{
        List<OrderResReqDto> orders=orderService.getAll();
        ApiResponse apiResponse=new ApiResponse(true,"Your Orders",orders);
        return ResponseEntity.ok(apiResponse);
    }
}