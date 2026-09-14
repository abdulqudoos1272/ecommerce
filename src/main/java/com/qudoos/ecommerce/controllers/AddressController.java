package com.qudoos.ecommerce.controllers;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import com.qudoos.ecommerce.dtos.AddressResReqDto;
import com.qudoos.ecommerce.dtos.CreateAddressReqDto;
import com.qudoos.ecommerce.dtos.UpdateAddressReqDto;
import com.qudoos.ecommerce.services.AddressService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/address")
public class AddressController {
    private final AddressService addressService;
    public AddressController(AddressService addressService){
        this.addressService=addressService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateAddressReqDto createAddressReqDto) throws Exception{        
        AddressResReqDto saveAddress=addressService.create(createAddressReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Address Created Successfully",saveAddress);
        return ResponseEntity.ok(apiResponse); 
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll(){
        List<AddressResReqDto> existingAddress=addressService.getAll();
        ApiResponse apiResponse=new ApiResponse(true,"Available Addresss",existingAddress);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable (name = "id") Long id) throws Exception{
        AddressResReqDto exisAddressEntity=addressService.getById(id);
        ApiResponse apiResponse=new ApiResponse(true,"Address against this id",exisAddressEntity);  
        return ResponseEntity.ok(apiResponse); 
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable (name = "id") long id)throws Exception{
        addressService.delete(id);
        ApiResponse apiResponse = new ApiResponse(true,"Deleted Successfully",null);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateAddressReqDto updateAddressReqDto)throws Exception{
        AddressResReqDto addressEntity=addressService.update(updateAddressReqDto);
        ApiResponse apiResponse = new ApiResponse(true,"Update Successfully",addressEntity);
        return ResponseEntity.ok(apiResponse);
    }
}
