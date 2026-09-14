package com.qudoos.ecommerce.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qudoos.ecommerce.dtos.CreateCategoryReqDto;
import com.qudoos.ecommerce.dtos.UpdateCategoryReqDto;
import com.qudoos.ecommerce.services.CategoryService;
import com.qudoos.ecommerce.utils.ApiResponse;
import com.qudoos.ecommerce.dtos.CategoryResReqDto;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;




@RestController
@RequestMapping("api/category")
public class CategoryControler {

    private final CategoryService categoryService;
    public CategoryControler(CategoryService categoryService){
        this.categoryService=categoryService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateCategoryReqDto createCategoryReqDto){        
        CategoryResReqDto saveCategory=categoryService.create(createCategoryReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"category Created Successfully",saveCategory);
        return ResponseEntity.ok(apiResponse); 
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll(){
        List<CategoryResReqDto> existingCategory=categoryService.getAll();
        ApiResponse apiResponse=new ApiResponse(true,"Available Categories",existingCategory);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable (name = "id") Long id) throws Exception{
        CategoryResReqDto exisCategoryEntity=categoryService.getById(id);
        ApiResponse apiResponse=new ApiResponse(true,"Category against this id",exisCategoryEntity);  
        return ResponseEntity.ok(apiResponse); 
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable (name = "id") Long id)throws Exception{
        categoryService.delete(id);
        ApiResponse apiResponse = new ApiResponse(true,"Deleted Successfully",null);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateCategoryReqDto updateCategoryReqDto)throws Exception{
        CategoryResReqDto categoryEntity=categoryService.update(updateCategoryReqDto);
        ApiResponse apiResponse = new ApiResponse(true,"Update Successfully",categoryEntity);
        return ResponseEntity.ok(apiResponse);
    }
}
