package com.qudoos.ecommerce.services;

import java.util.Optional;


import org.springframework.stereotype.Component;

import com.qudoos.ecommerce.dtos.CreateUserReqDto;
import com.qudoos.ecommerce.dtos.UserResponseDto;
import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.entities.RoleEntity;
import com.qudoos.ecommerce.repositories.RoleRepository;
import com.qudoos.ecommerce.repositories.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;

import jakarta.transaction.Transactional;

@Component
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final BCryptPasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,RoleRepository roleRepository) {
        this.userRepository = userRepository;
        this.roleRepository=roleRepository;
        this.passwordEncoder=new BCryptPasswordEncoder();
    }

    @Transactional
    public UserResponseDto create(CreateUserReqDto createUserReqDto) throws Exception{
        
        String email=createUserReqDto.getEmail();
        Optional<UserEntity> existingUser=userRepository.findByEmail(email);
        if(existingUser.isPresent()){
            throw new Exception("Email already registered");
        }

        Long roleId=createUserReqDto.getRoleId();
        Optional<RoleEntity> existingRole=roleRepository.findById(roleId);
        if(existingRole.isEmpty()){
            throw new Exception("Role Cannot exists");
        }
        UserEntity userEntity=new UserEntity();

        userEntity.setFirstName(createUserReqDto.getFirstName());
        userEntity.setLastName(createUserReqDto.getLastName());
        userEntity.setEmail(createUserReqDto.getEmail());
        userEntity.setPassword(passwordEncoder.encode(createUserReqDto.getPassword()));

        RoleEntity roleEntity=existingRole.get();
        userEntity.setRole(roleEntity);

        userEntity=userRepository.save(userEntity);
        return response(userEntity);
    }
    
    private UserResponseDto response(UserEntity userEntity)
    {
        UserResponseDto userResponseDto=new UserResponseDto();
        userResponseDto.setFirstName(userEntity.getFirstName());
        userResponseDto.setLastName(userEntity.getLastName());
        userResponseDto.setEmail(userEntity.getEmail());
        userResponseDto.setRoleName(userEntity.getRole().getName());
        userResponseDto.setCreatedAt(userEntity.getCreatedAt());
        return userResponseDto;
    }
}