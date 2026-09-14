package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UpdatePaymentStatusReqDto {

    @NotNull(message = "Id is required")
    private Long id;

    @NotNull(message = "Status is required")
    private String status;
}