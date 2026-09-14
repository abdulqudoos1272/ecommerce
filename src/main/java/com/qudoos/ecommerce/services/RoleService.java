package com.qudoos.ecommerce.services;

import org.springframework.stereotype.Component;

import java.util.List;
import com.qudoos.ecommerce.dtos.RoleResReqDto;
import java.util.stream.Collectors;
import java.util.Optional;
import com.qudoos.ecommerce.dtos.CreateRoleReqDto;
import com.qudoos.ecommerce.dtos.UpdateRoleReqDto;
import com.qudoos.ecommerce.entities.RoleEntity;
import com.qudoos.ecommerce.repositories.RoleRepository;

@Component
public class RoleService {
    private final RoleRepository roleRepository;
    public RoleService(RoleRepository roleRepository){
        this.roleRepository=roleRepository;
    }   

    public RoleResReqDto create(CreateRoleReqDto createRoleReqDto){

        RoleEntity roleEntity=new RoleEntity();

        roleEntity.setName(createRoleReqDto.getName());
        
        roleEntity=roleRepository.save(roleEntity);
        return response(roleEntity);
    }

    public List<RoleResReqDto> getAll(){
        List<RoleEntity> existingRoles=roleRepository.findAll();
        return existingRoles.stream().map(this::response).collect(Collectors.toList());
    }

    public RoleResReqDto getById(Long id) throws Exception{
        Optional<RoleEntity> existingRole=roleRepository.findById(id);
        if (existingRole.isEmpty()) {
            throw new Exception("Role Cannot Exists");
        }
        else{
            RoleEntity roleEntity=existingRole.get();
            return response(roleEntity);
        }

    }

    public RoleResReqDto update(UpdateRoleReqDto updateRoleRedDto)throws Exception{
        Long id=updateRoleRedDto.getId();
        Optional<RoleEntity> existingRole=roleRepository.findById(id);
        if(existingRole.isEmpty()){
            throw new Exception("Role Cannot Exists");
        }
        else{
            RoleEntity roleEntity=existingRole.get();
            roleEntity.setName(updateRoleRedDto.getName());
            roleEntity=roleRepository.save(roleEntity);
            return response(roleEntity);
        }
    }
    
    public void delete(Long id)throws Exception{
        Optional<RoleEntity> existingRole=roleRepository.findById(id);
        if(existingRole.isEmpty()){
            throw new Exception("Role Cannot Exists");
        }
        RoleEntity roleEntity=existingRole.get();
        if(!(roleEntity.getUsers().isEmpty())){
            throw new Exception("This Role used by User you cannot delete");
        }
        roleRepository.deleteById(id);
        return;
    }
    private RoleResReqDto response(RoleEntity roleEntity){
    RoleResReqDto dto=new RoleResReqDto();
    dto.setId(roleEntity.getId());
    dto.setName(roleEntity.getName());
    return dto;
}
}
