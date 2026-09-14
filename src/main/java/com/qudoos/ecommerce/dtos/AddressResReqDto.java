package com.qudoos.ecommerce.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AddressResReqDto {
 
    private Long id;
    private String homeNumber;
    private String street;
    private String city;
    private String zipCode;
    private String country;
    private Long userId;     
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
