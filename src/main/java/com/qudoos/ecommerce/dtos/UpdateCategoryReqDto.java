package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateCategoryReqDto {
    @NotNull(message = "Id is required")
    private Long id;

    @NotBlank(message = "Description cannot be empty")
    private String description;    
}
