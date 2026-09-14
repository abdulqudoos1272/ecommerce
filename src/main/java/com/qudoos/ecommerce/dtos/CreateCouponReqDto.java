package com.qudoos.ecommerce.dtos;

import java.time.LocalDateTime;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateCouponReqDto {

    @NotBlank(message = "Coupon code cannot be empty")
    private String code;

    @NotNull(message = "Discount percentage is required")
    @Positive(message = "Discount must be greater than 0")
    private Double discountPercentage;

    @NotNull(message = "Expiry date is required")
    private LocalDateTime expiryDate;
}