package com.qudoos.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.CartEntity;

@Repository
public interface CartRepository extends JpaRepository<CartEntity,Long>{ 
    Optional<CartEntity> findByUserEmail(String email);
}
