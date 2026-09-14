package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CreateAddressReqDto {
    @NotBlank(message = "House Number cannot be empty")
    private String houseNumber;

    @NotBlank(message = "Street cannot be empty")
    private String street;

    @NotBlank(message = "City cannot be empty")
    private String city;

    @NotBlank(message = "Zip code cannot be empty")
    private String zipCode;

    @NotBlank(message = "Country cannot be empty")
    private String country;
    
    @NotNull(message = "userId cannot be empty")
    private Long userId;
}
