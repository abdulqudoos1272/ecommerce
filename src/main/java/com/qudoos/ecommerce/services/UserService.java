package com.qudoos.ecommerce.services;

import java.util.Optional;


import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.dtos.CreateUserReqDto;
import com.qudoos.ecommerce.dtos.RegisterUserReqDto;
import com.qudoos.ecommerce.dtos.UserResponseDto;
import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.entities.RoleEntity;
import com.qudoos.ecommerce.repositories.RoleRepository;
import com.qudoos.ecommerce.repositories.UserRepository;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;

import jakarta.transaction.Transactional;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository,RoleRepository roleRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.roleRepository=roleRepository;
        this.passwordEncoder = passwordEncoder;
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

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public UserResponseDto getCurrentUser()throws Exception{
        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        Optional<UserEntity> existingUser=userRepository.findByEmail(email);
        if(existingUser.isEmpty()){
            throw new Exception("User not found");   
        }
        return response(existingUser.get());
    }

    @Transactional
    public UserResponseDto register(RegisterUserReqDto registerUserReqDto) throws Exception{
        Optional<RoleEntity> existingRole=roleRepository.findByName("CUSTOMER");
        if(existingRole.isEmpty()){
            throw new Exception("Role Not Exists");
        }

        CreateUserReqDto createUserReqDto=new CreateUserReqDto();

        createUserReqDto.setFirstName(registerUserReqDto.getFirstName());
        createUserReqDto.setLastName(registerUserReqDto.getLastName());
        createUserReqDto.setEmail(registerUserReqDto.getEmail());
        createUserReqDto.setPassword(registerUserReqDto.getPassword());
        createUserReqDto.setRoleId(existingRole.get().getId());
        return create(createUserReqDto);
    }
    
    private UserResponseDto response(UserEntity userEntity)
    {
        UserResponseDto userResponseDto=new UserResponseDto();
        userResponseDto.setId(userEntity.getId());
        userResponseDto.setFirstName(userEntity.getFirstName());
        userResponseDto.setLastName(userEntity.getLastName());
        userResponseDto.setEmail(userEntity.getEmail());
        userResponseDto.setRoleName(userEntity.getRole().getName());
        userResponseDto.setCreatedAt(userEntity.getCreatedAt());
        return userResponseDto;
    }
}