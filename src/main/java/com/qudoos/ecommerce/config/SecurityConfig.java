package com.qudoos.ecommerce.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig{
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception{
        http
        .csrf(csrf -> csrf.disable())
        .authorizeHttpRequests(auth -> auth
            //category, brand, and product EndPoints
            .requestMatchers(HttpMethod.GET,"/api/category/**","/api/brand/**","/api/product/**").permitAll()            //Acess Anyone
            .requestMatchers("/api/category/**","/api/brand/**","/api/product/**").hasRole("ADMIN")                         //Acess Only Admin 

            //Role EndPoints
            .requestMatchers("/api/role/**").hasRole("ADMIN")  //Only admin can access roles

            //User EndPoints
            .requestMatchers(HttpMethod.POST, "/api/app_user/register").permitAll()
            .requestMatchers(HttpMethod.GET, "/api/app_user/me").authenticated()
            .requestMatchers("/api/app_user/**").hasRole("ADMIN")     
            
            //Address EndPoints
            .requestMatchers("/api/address/**").authenticated()

            //cart Endpoints
            .requestMatchers("/api/cart/**").authenticated()
            
            //wishList Endpoints
            .requestMatchers("/api/wishlist").authenticated()

            //order Endpoints
            .requestMatchers("/api/order/**").authenticated()

            //payment Endpoints
            .requestMatchers("/api/payment/status").hasRole("ADMIN")
            .requestMatchers("/api/payment/**").authenticated()
            
            //Review EndPoinsts
            .requestMatchers("/api/review/product").permitAll()
            .requestMatchers(HttpMethod.GET,"/api/review/**").hasRole("ADMIN")
            .requestMatchers("/api/review/**").authenticated()

            //Coupon EndPoints
            .requestMatchers("/api/coupon/**").hasRole("ADMIN")

            
            //Other EndPoinsts
            .requestMatchers("/api/**").authenticated()
            .anyRequest().denyAll()

        );

            http.httpBasic(Customizer.withDefaults());      
        return http.build();
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }
}