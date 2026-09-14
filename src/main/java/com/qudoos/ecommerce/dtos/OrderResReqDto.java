package com.qudoos.ecommerce.dtos;

import java.time.LocalDateTime;
import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderResReqDto {
    private Long id;
    private Long userId;
    private Long addressId;
    private String status;
    private Double totalAmount;
    private List<OrderItemResReqDto> items;
    private LocalDateTime orderDate;
}