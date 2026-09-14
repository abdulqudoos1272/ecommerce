package com.qudoos.ecommerce.controllers;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qudoos.ecommerce.dtos.ProductResReqDto;
import com.qudoos.ecommerce.dtos.CreateProductReqDto;
import com.qudoos.ecommerce.dtos.UpdateProductReqDto;
import com.qudoos.ecommerce.services.ProductService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/product")
public class ProductController {
    private final  ProductService productService;
    public ProductController(ProductService productService){
        this.productService=productService;
    }
    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateProductReqDto createProductReqDto) throws Exception{        
        ProductResReqDto saveProduct=productService.create(createProductReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Product Created Successfully",saveProduct);
        return ResponseEntity.ok(apiResponse); 
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll(){
        List<ProductResReqDto> existingProduct=productService.getAll();
        ApiResponse apiResponse=new ApiResponse(true,"Available Products",existingProduct);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable (name = "id") Long id) throws Exception{
        ProductResReqDto exisProductEntity=productService.getById(id);
        ApiResponse apiResponse=new ApiResponse(true,"Product against this id",exisProductEntity);  
        return ResponseEntity.ok(apiResponse); 
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable (name = "id") long id)throws Exception{
        productService.delete(id);
        ApiResponse apiResponse = new ApiResponse(true,"Product deleted successfully",null);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateProductReqDto updateProductReqDto)throws Exception{
        ProductResReqDto productEntity=productService.update(updateProductReqDto);
        ApiResponse apiResponse = new ApiResponse(true,"Product Update Successfully",productEntity);
        return ResponseEntity.ok(apiResponse);
    }
}
