package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class UpdateRoleReqDto {
    @NotNull(message = "Id Cannot be empty")
    private Long id;

    @NotBlank(message = "Name cannot be empty")
    private String name;
}
