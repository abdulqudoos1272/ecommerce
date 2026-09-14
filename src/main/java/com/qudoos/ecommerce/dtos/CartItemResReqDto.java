package com.qudoos.ecommerce.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CartItemResReqDto {
    private Long id;
    private Long productId;
    private String productName;
    private int productQuantity;
    private double subTotal;
}
