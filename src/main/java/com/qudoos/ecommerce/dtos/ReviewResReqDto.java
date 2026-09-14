package com.qudoos.ecommerce.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReviewResReqDto {

    private Long id;
    private Long userId;
    private String userFirstName;
    private Long productId;
    private Integer rating;
    private String comment;
    private LocalDateTime createdAt;
}
