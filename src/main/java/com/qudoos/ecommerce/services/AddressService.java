package com.qudoos.ecommerce.services;
import com.qudoos.ecommerce.repositories.AddressRepository;
import com.qudoos.ecommerce.repositories.UserRepository;

import jakarta.transaction.Transactional;

import java.util.Optional;
import java.util.stream.Collectors;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.server.ResponseStatusException;

import com.qudoos.ecommerce.dtos.AddressResReqDto;
import com.qudoos.ecommerce.dtos.CreateAddressReqDto;
import com.qudoos.ecommerce.dtos.UpdateAddressReqDto;
import com.qudoos.ecommerce.entities.AddressEntity;
import com.qudoos.ecommerce.entities.UserEntity;

@Service
public class AddressService {
    private final AddressRepository addressRepository;
    private final UserRepository userRepository;

    public AddressService(AddressRepository addressRepository, UserRepository userRepository){
        this.addressRepository = addressRepository;
        this.userRepository = userRepository;
    }

    private UserEntity getCurrentUser(){
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String email=authentication.getName();
        Optional<UserEntity> existingUser=userRepository.findByEmail(email);
        if(existingUser.isEmpty()){
            throw new ResponseStatusException(HttpStatus.UNAUTHORIZED,"User not Found");
        }
        return existingUser.get();
    }

    public AddressResReqDto create(CreateAddressReqDto createAddressReqDto)throws Exception{

        UserEntity userEntity=getCurrentUser();
        AddressEntity addressEntity=new AddressEntity();

        addressEntity.setHouseNumber(createAddressReqDto.getHouseNumber());
        addressEntity.setStreet(createAddressReqDto.getStreet());
        addressEntity.setCity(createAddressReqDto.getCity());
        addressEntity.setZipCode(createAddressReqDto.getZipCode());
        addressEntity.setCountry(createAddressReqDto.getCountry());
        addressEntity.setUser(userEntity);
        addressEntity=addressRepository.save(addressEntity);
        return response(addressEntity);
    }

     public List<AddressResReqDto> getAll() {
        UserEntity userEntity = getCurrentUser();
        return addressRepository.findByUserEmail(userEntity.getEmail())
                .stream()
                .map(this::response)
                .collect(Collectors.toList());
    }
    
    @Transactional
    public void delete(long id)throws Exception{
        String email = getCurrentUser().getEmail();
        
        Optional<AddressEntity> existingAddress=addressRepository.findByIdAndUserEmail(id, email);
        if(existingAddress.isEmpty()){
            throw new Exception("Address Cannot Exists");
        }
        addressRepository.delete(existingAddress.get());
        return;
    }
    
    public AddressResReqDto update(UpdateAddressReqDto updateAddressRedDto)throws Exception{

        String email = getCurrentUser().getEmail();

        Long id=updateAddressRedDto.getId();
        Optional<AddressEntity> existingAddress=addressRepository.findByIdAndUserEmail(id,email);
        if(existingAddress.isEmpty()){
            throw new Exception("Address Cannot Exists");
        }
        else{
            AddressEntity addressEntity=existingAddress.get();

            addressEntity.setHouseNumber(updateAddressRedDto.getHouseNumber());
            addressEntity.setStreet(updateAddressRedDto.getStreet());
            addressEntity.setCity(updateAddressRedDto.getCity());
            addressEntity.setZipCode(updateAddressRedDto.getZipCode());
            addressEntity.setCountry(updateAddressRedDto.getCountry());
            addressEntity=addressRepository.save(addressEntity);
            return response(addressEntity);
        }
    }
    private AddressResReqDto response(AddressEntity addressEntity){
        AddressResReqDto addressResponseDto=new AddressResReqDto();
        addressResponseDto.setId(addressEntity.getId());
        addressResponseDto.setHomeNumber(addressEntity.getHouseNumber());
        addressResponseDto.setStreet(addressEntity.getStreet());
        addressResponseDto.setCity(addressEntity.getCity());
        addressResponseDto.setZipCode(addressEntity.getZipCode());
        addressResponseDto.setCountry(addressEntity.getCountry());
        addressResponseDto.setCreatedAt(addressEntity.getCreatedAt());
        addressResponseDto.setUpdatedAt(addressEntity.getUpdatedAt());
        addressResponseDto.setUserId(addressEntity.getUser().getId());
        return addressResponseDto;
    }
}
