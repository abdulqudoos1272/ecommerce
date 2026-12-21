package com.qudoos.ecommerce.dtos;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RegisterUserReqDto {

    @NotBlank(message = "First name cannot be empty")
    private String firstName;

    private String lastName;

    @NotBlank(message = "Email cannot be empty")
    @Email(message = "Write Correct email")
    private String email;

    @NotBlank(message = "Password cannot be empty")
    private String password;
}