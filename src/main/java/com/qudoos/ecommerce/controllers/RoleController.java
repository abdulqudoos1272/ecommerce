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
import com.qudoos.ecommerce.dtos.RoleResReqDto;   
import com.qudoos.ecommerce.dtos.CreateRoleReqDto;
import com.qudoos.ecommerce.dtos.UpdateRoleReqDto;
import com.qudoos.ecommerce.services.RoleService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/role")
public class RoleController {
    private final RoleService roleService;
    public RoleController(RoleService roleService){
        this.roleService=roleService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateRoleReqDto createRoleReqDto){        
        RoleResReqDto saveRole=roleService.create(createRoleReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Role Created Successfully",saveRole);
        return ResponseEntity.ok(apiResponse); 
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll(){
        List<RoleResReqDto> existingRole=roleService.getAll();
        ApiResponse apiResponse=new ApiResponse(true,"Available Roles",existingRole);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("{id}")
    public ResponseEntity<ApiResponse> getById(@PathVariable (name = "id") Long id) throws Exception{
        RoleResReqDto exisRoleEntity=roleService.getById(id);
        ApiResponse apiResponse=new ApiResponse(true,"Role against this id",exisRoleEntity);  
        return ResponseEntity.ok(apiResponse); 
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable (name = "id") long id)throws Exception{
        roleService.delete(id);
        ApiResponse apiResponse = new ApiResponse(true,"Deleted Successfully",null);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateRoleReqDto updateRoleReqDto)throws Exception{
        RoleResReqDto roleEntity=roleService.update(updateRoleReqDto);
        ApiResponse apiResponse = new ApiResponse(true,"Update Successfully",roleEntity);
        return ResponseEntity.ok(apiResponse);
    }
    
}
