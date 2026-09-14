package com.qudoos.ecommerce.dtos;

import java.util.List;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartResReqDto {
    private Long id;
    private Long userId;
    private List<CartItemResReqDto> items;
    private double subTotal;
}
