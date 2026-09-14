package com.qudoos.ecommerce.dtos;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ToggleWishlistReqDto {

    @NotNull(message = "User is required")
    private Long userId;

    @NotNull(message = "Product is required")
    private Long productId;
}