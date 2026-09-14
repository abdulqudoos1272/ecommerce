package com.qudoos.ecommerce.services;

import org.springframework.stereotype.Component;
import java.util.Optional;
import java.util.List;
import com.qudoos.ecommerce.dtos.ProductResReqDto;
import java.util.stream.Collectors;
import com.qudoos.ecommerce.dtos.CreateProductReqDto;
import com.qudoos.ecommerce.dtos.UpdateProductReqDto;
import com.qudoos.ecommerce.entities.BrandEntity;
import com.qudoos.ecommerce.entities.CategoryEntity;
import com.qudoos.ecommerce.entities.ProductEntity;
import com.qudoos.ecommerce.repositories.BrandRepository;
import com.qudoos.ecommerce.repositories.CategoryRepository;
import com.qudoos.ecommerce.repositories.ProductRepository;

@Component
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;
    private final BrandRepository brandRepository;
    public ProductService(ProductRepository productRepository, CategoryRepository categoryRepository, BrandRepository brandRepository){
        this.productRepository=productRepository; 
        this.categoryRepository=categoryRepository;
        this.brandRepository=brandRepository;  
    }


    public ProductResReqDto create(CreateProductReqDto createProductReqDto)throws Exception{
        Long categoryId=createProductReqDto.getCategoryId();
        Long brandId=createProductReqDto.getBrandId();

        Optional<CategoryEntity> existingCategory=categoryRepository.findById(categoryId);
        Optional<BrandEntity> existingBrand =brandRepository.findById(brandId);
        if (existingCategory.isEmpty()) {
            throw new Exception("Category does not Exist");
        }
        if (existingBrand.isEmpty()) {
            throw new Exception("Brand does not Exist");
        }

        ProductEntity productEntity=new ProductEntity();
        productEntity.setName(createProductReqDto.getName());
        productEntity.setDescription(createProductReqDto.getDescription());
        productEntity.setPrice(createProductReqDto.getPrice());
        productEntity.setStock(createProductReqDto.getStock());
        productEntity.setCategory(existingCategory.get());
        productEntity.setBrand(existingBrand.get());
        productEntity=productRepository.save(productEntity);
        return response(productEntity);
    }

    public List<ProductResReqDto> getAll(){
        List<ProductEntity> existingProducts=productRepository.findAll();
        return existingProducts.stream().map(this::response).collect(Collectors.toList());
    }

    public ProductResReqDto getById(Long id) throws Exception{
        Optional<ProductEntity> existingProduct=productRepository.findById(id);
        if (existingProduct.isEmpty()) {
            throw new Exception("Product Cannot Exists");
        }
        else{
            ProductEntity productEntity=existingProduct.get();
            return response(productEntity);
        }
    }

    public ProductResReqDto update(UpdateProductReqDto updateProductRedDto)throws Exception{
        Long id=updateProductRedDto.getId();
        Optional<ProductEntity> existingProduct=productRepository.findById(id);
        if(existingProduct.isEmpty()){
            throw new Exception("Product Cannot Exists");
        }
        else{
            ProductEntity productEntity=existingProduct.get();
            productEntity.setDescription(updateProductRedDto.getDescription());
            productEntity.setPrice(updateProductRedDto.getPrice());
            productEntity.setStock(updateProductRedDto.getStock());
            productEntity=productRepository.save(productEntity);
            return response(productEntity);
        }
    }
    
    public void delete(long id)throws Exception{
        Optional<ProductEntity> existingProduct=productRepository.findById(id);
        if(existingProduct.isEmpty()){
            throw new Exception("Product Cannot Exists");
        }
        else{
            productRepository.deleteById(id);
            return;
        }
    }
    private ProductResReqDto response(ProductEntity productEntity){
    ProductResReqDto dto=new ProductResReqDto();
    dto.setId(productEntity.getId());
    dto.setName(productEntity.getName());
    dto.setDescription(productEntity.getDescription());
    dto.setPrice(productEntity.getPrice());
    dto.setStock(productEntity.getStock());
    dto.setCategoryId(productEntity.getCategory().getId());
    dto.setCategoryName(productEntity.getCategory().getName());
    dto.setBrandId(productEntity.getBrand().getId());
    dto.setBrandName(productEntity.getBrand().getName());
    dto.setCreatedAt(productEntity.getCreatedAt());
    dto.setUpdatedAt(productEntity.getUpdatedAt());
    return dto;
}
}
