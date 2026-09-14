package com.qudoos.ecommerce.services;

import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;
import com.qudoos.ecommerce.dtos.BrandResReqDto;
import java.util.stream.Collectors;

import com.qudoos.ecommerce.dtos.CreateBrandReqDto;
import com.qudoos.ecommerce.dtos.UpdateBrandReqDto;
import com.qudoos.ecommerce.entities.BrandEntity;
import com.qudoos.ecommerce.repositories.BrandRepository;


@Component
public class BrandService {
    private final BrandRepository brandRepository;
    public BrandService(BrandRepository brandRepository){
        this.brandRepository=brandRepository;
    }   

    public BrandResReqDto create(CreateBrandReqDto createBrandReqDto){
        BrandEntity brandEntity=new BrandEntity();
        brandEntity.setName(createBrandReqDto.getName());
        brandEntity.setCountry(createBrandReqDto.getCountry());
        brandEntity=brandRepository.save(brandEntity);
        return response(brandEntity);
    }

    public List<BrandResReqDto> getAll(){
        List<BrandEntity> existingBrands=brandRepository.findAll();
        return existingBrands.stream().map(this::response).collect(Collectors.toList());
    }

    public BrandResReqDto getById(Long id) throws Exception{
        Optional<BrandEntity> existingbrand=brandRepository.findById(id);
        if (existingbrand.isEmpty()) {
            throw new Exception("Brand Cannot Exists");
        }
        else{
            BrandEntity brandEntity=existingbrand.get();
            return response(brandEntity);
        }

    }

    public BrandResReqDto update(UpdateBrandReqDto updateBrandRedDto)throws Exception{
        Long id=updateBrandRedDto.getId();
        Optional<BrandEntity> existingBrand=brandRepository.findById(id);
        if(existingBrand.isEmpty()){
            throw new Exception("Brand Cannot Exists");
        }
        else{
            BrandEntity brandEntity=existingBrand.get();
            brandEntity.setCountry(updateBrandRedDto.getCountry());
            brandEntity=brandRepository.save(brandEntity);
            return response(brandEntity);
        }
    }

    public void delete(long id)throws Exception{
        Optional<BrandEntity> existingBrand=brandRepository.findById(id);
        if(existingBrand.isEmpty()){
            throw new Exception("Brand Cannot Exists");
        }
        BrandEntity brandEntity=existingBrand.get();
        if(!(brandEntity.getProduct().isEmpty())){
            throw new Exception("This brand used by products you cannot delete");
        }
        brandRepository.deleteById(id);
        return;
    }
    private BrandResReqDto response(BrandEntity brandEntity){
    BrandResReqDto dto=new BrandResReqDto();
    dto.setId(brandEntity.getId());
    dto.setName(brandEntity.getName());
    dto.setCountry(brandEntity.getCountry());
    dto.setCreatedAt(brandEntity.getCreatedAt());
    dto.setUpdatedAt(brandEntity.getUpdatedAt());
    return dto;
}
}