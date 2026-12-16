package com.qudoos.ecommerce.security;
import java.util.Optional;

import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.repositories.UserRepository;

@Service
public class CustomUserDetailsService implements UserDetailsService{
    private final UserRepository userRepository;

    public CustomUserDetailsService(UserRepository userRepository){
        this.userRepository=userRepository;
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException{

        Optional<UserEntity> existingUser=userRepository.findByEmail(email);
        if(existingUser.isEmpty()){

            throw new UsernameNotFoundException("User not Found");
        } 
        
        UserEntity userEntity=existingUser.get();

        return User.builder()
        .username(userEntity.getEmail())
        .password(userEntity.getPassword())
        .roles(userEntity.getRole().getName())
        .build();
    } 
}
