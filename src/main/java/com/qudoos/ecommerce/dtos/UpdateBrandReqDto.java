package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateBrandReqDto {
    @NotNull(message = "Id is required")
    private Long id;

    @NotBlank(message = "Country Cannot be Empty")
    private String country;    
}
