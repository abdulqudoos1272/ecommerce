package com.qudoos.ecommerce.dtos;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class WishListResDto {
    private Long id;
    private Long userId;
    private Long productId;
    private String productName;
    private Double productPrice;
    private LocalDateTime createdAt;
}
