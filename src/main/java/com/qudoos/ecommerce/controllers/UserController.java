package com.qudoos.ecommerce.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.qudoos.ecommerce.dtos.CreateUserReqDto;
import com.qudoos.ecommerce.dtos.RegisterUserReqDto;
import com.qudoos.ecommerce.dtos.UserResponseDto;
import com.qudoos.ecommerce.services.UserService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;



@RestController
@RequestMapping("api/app_user")
public class UserController {
    private final UserService userService;
    public UserController(UserService userService){
        this.userService=userService;
    }
    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateUserReqDto createUserReqDto) throws Exception{
        UserResponseDto saveUser=userService.create(createUserReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"User saved Sucessfully",saveUser);
        return ResponseEntity.ok(apiResponse); 
    }

    @PostMapping("/register")
    public ResponseEntity<ApiResponse> register(@Valid @RequestBody RegisterUserReqDto registerUserReqDto) throws Exception{
        UserResponseDto saveUser=userService.register(registerUserReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"User saved Sucessfully",saveUser);
        return ResponseEntity.ok(apiResponse); 
    }

    @GetMapping("/me")
    public ResponseEntity<ApiResponse> getCurrentUser() throws Exception{
        UserResponseDto currentUser=userService.getCurrentUser();
        ApiResponse apiResponse = new ApiResponse(true,"User Fetch Sucessfully",currentUser);
        return ResponseEntity.ok(apiResponse);
    }
}