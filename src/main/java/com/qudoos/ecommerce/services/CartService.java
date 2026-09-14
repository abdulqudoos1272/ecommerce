package com.qudoos.ecommerce.services;

import java.util.Optional;
import org.springframework.stereotype.Component;
import com.qudoos.ecommerce.entities.CartEntity;
import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.repositories.CartRepository;
import com.qudoos.ecommerce.repositories.UserRepository;

@Component
public class CartService {
    private final CartRepository cartRepository;
    private final UserRepository userRepository;
    public CartService(CartRepository cartRepository,UserRepository userRepository){
        this.cartRepository=cartRepository;
        this.userRepository=userRepository;
    }

    public CartEntity getOrCreate(Long userId)throws Exception{
        Optional<CartEntity> cartEntity=cartRepository.findByUserId(userId);
        if(cartEntity.isPresent()){
            return cartEntity.get();
        }
        Optional<UserEntity> existingUser=userRepository.findById(userId);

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