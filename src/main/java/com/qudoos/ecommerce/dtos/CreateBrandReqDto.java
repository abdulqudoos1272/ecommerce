package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CreateBrandReqDto {

    @NotBlank(message = "Name Cannot be Empty")
    private String name;

    @NotBlank(message = "country Cannot be Empty")
    private String country;
}
