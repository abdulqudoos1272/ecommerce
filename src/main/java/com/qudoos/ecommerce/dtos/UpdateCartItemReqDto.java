package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCartItemReqDto {
    
    @NotNull(message = "Id is required")
    private Long id;

    @NotNull(message = "Quantity is required")
    @Min(value = 1,message = "Select Quntity atleast 1")
    private Integer quantity;    
}