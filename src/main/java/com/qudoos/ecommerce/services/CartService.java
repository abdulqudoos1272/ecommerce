package com.qudoos.ecommerce.services;

import java.util.Optional;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.entities.CartEntity;
import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.repositories.CartRepository;
import com.qudoos.ecommerce.repositories.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class CartService {
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    public CartService(CartRepository cartRepository,UserRepository userRepository){
        this.cartRepository=cartRepository;
        this.userRepository=userRepository;
    }

    @Transactional
    public CartEntity getOrCreate()throws Exception{

        Authentication authentication=SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();

        Optional<CartEntity> cartEntity=cartRepository.findByUserEmail(email);
        if(cartEntity.isPresent()){
            return cartEntity.get();
        }
        Optional<UserEntity> existingUser=userRepository.findByEmail(email);

        if(existingUser.isEmpty()){
            throw new Exception("User not exists");
        }
        else{
            CartEntity cartEntity2=new CartEntity();
            cartEntity2.setUser(existingUser.get());
            cartEntity2=cartRepository.save(cartEntity2);
            return cartEntity2;    
        }
    }
}