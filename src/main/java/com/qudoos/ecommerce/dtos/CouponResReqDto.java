package com.qudoos.ecommerce.dtos;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CouponResReqDto {
    private Long id;
    private String code;
    private Double discountPercentage;
    private LocalDateTime expiryDate;
    private Boolean active;
    private LocalDateTime createdAt;
}