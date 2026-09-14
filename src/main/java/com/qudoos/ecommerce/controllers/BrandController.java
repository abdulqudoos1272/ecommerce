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
import com.qudoos.ecommerce.dtos.BrandResReqDto;  
import java.util.List;
import com.qudoos.ecommerce.dtos.CreateBrandReqDto;
import com.qudoos.ecommerce.dtos.UpdateBrandReqDto;
import com.qudoos.ecommerce.services.BrandService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/brand")
public class BrandController {
    private final BrandService brandService;
    public BrandController(BrandService brandService){
        this.brandService=brandService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateBrandReqDto createBrandReqDto){        
        BrandResReqDto saveBrand=brandService.create(createBrandReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Brand Created Successfully",saveBrand);
        return ResponseEntity.ok(apiResponse); 
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll(){
        List<BrandResReqDto> existingBrand=brandService.getAll();
        ApiResponse apiResponse=new ApiResponse(true,"Available Brands",existingBrand);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable (name = "id") Long id) throws Exception{
        BrandResReqDto exisBrandEntity=brandService.getById(id);
        ApiResponse apiResponse=new ApiResponse(true,"Brand against this id",exisBrandEntity);  
        return ResponseEntity.ok(apiResponse); 
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable (name = "id") long id)throws Exception{
        brandService.delete(id);
        ApiResponse apiResponse = new ApiResponse(true,"Deleted Successfully",null);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateBrandReqDto updateBrandReqDto)throws Exception{
        BrandResReqDto brandEntity=brandService.update(updateBrandReqDto);
        ApiResponse apiResponse = new ApiResponse(true,"Update Successfully",brandEntity);
        return ResponseEntity.ok(apiResponse);
    }
}