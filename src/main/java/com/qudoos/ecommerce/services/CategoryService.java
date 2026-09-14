package com.qudoos.ecommerce.services;

import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Component;

import com.qudoos.ecommerce.dtos.CategoryResReqDto;
import com.qudoos.ecommerce.dtos.CreateCategoryReqDto;
import com.qudoos.ecommerce.dtos.UpdateCategoryReqDto;
import com.qudoos.ecommerce.entities.CategoryEntity;
import com.qudoos.ecommerce.repositories.CategoryRepository;
import java.util.stream.Collectors;

@Component
public class CategoryService {

    private final CategoryRepository categoryRepository;
    public CategoryService(CategoryRepository categoryRepository){
        this.categoryRepository=categoryRepository;
    }

    public CategoryResReqDto create(CreateCategoryReqDto createCategoryReqDto){

        CategoryEntity categoryEntity=new CategoryEntity();
        categoryEntity.setName(createCategoryReqDto.getName());
        categoryEntity.setDescription(createCategoryReqDto.getDescription());
        categoryEntity=categoryRepository.save(categoryEntity);
        return response(categoryEntity);
    }

    public List<CategoryResReqDto> getAll(){
        List<CategoryEntity> existingCategories=categoryRepository.findAll();
        return existingCategories.stream().map(this::response).collect(Collectors.toList());
    }

    public CategoryResReqDto getById(Long id) throws Exception{
        Optional<CategoryEntity> existingcategory=categoryRepository.findById(id);
        if (existingcategory.isEmpty()) {
            throw new Exception("Category Cannot Exists");
        }
        else{
            CategoryEntity categoryEntity=existingcategory.get();
            return response(categoryEntity);
        }
    }

    public CategoryResReqDto update(UpdateCategoryReqDto updateCategoryRedDto)throws Exception{
        Long id=updateCategoryRedDto.getId();
        Optional<CategoryEntity> existingCategory=categoryRepository.findById(id);
        if(existingCategory.isEmpty()){
            throw new Exception("Category Cannot Exists");
        }
        else{
            CategoryEntity categoryEntity=existingCategory.get();
            categoryEntity.setDescription(updateCategoryRedDto.getDescription());
            categoryEntity=categoryRepository.save(categoryEntity);
            return response(categoryEntity);

        }
    }
    
    public void delete(Long id)throws Exception{
        Optional<CategoryEntity> existingCategory=categoryRepository.findById(id);
        if(existingCategory.isEmpty()){
            throw new Exception("Category Cannot Exists");
        }
        CategoryEntity categoryEntity=existingCategory.get();
        if(!(categoryEntity.getProduct().isEmpty())){
            throw new Exception("This category used by products you cannot delete");
        }
        categoryRepository.deleteById(id);
        return;
    }

    private CategoryResReqDto response(CategoryEntity categoryEntity){
    CategoryResReqDto dto=new CategoryResReqDto();
    dto.setId(categoryEntity.getId());
    dto.setName(categoryEntity.getName());
    dto.setDescription(categoryEntity.getDescription());
    dto.setCreatedAt(categoryEntity.getCreatedAt());
    dto.setUpdatedAt(categoryEntity.getUpdatedAt());
    return dto;
}
}
