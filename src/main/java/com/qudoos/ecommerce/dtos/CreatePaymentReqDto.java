package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreatePaymentReqDto {

    @NotNull(message = "Order is required")
    private Long orderId;

    @NotNull(message = "Payment method is required")
    private String method;
}