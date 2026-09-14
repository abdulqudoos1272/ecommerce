package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateOrderReqDto {

    @NotNull(message = "UserId is required")
    private Long userId;

    @NotNull(message = "AddressId is required")
    private Long addressId;

    private String couponCode;
}