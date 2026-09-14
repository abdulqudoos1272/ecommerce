package com.qudoos.ecommerce.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.CartItemEntity;

@Repository
public interface CartItemRepository extends JpaRepository<CartItemEntity,Long>{
    Optional<CartItemEntity> findByCartIdAndProductId(Long cartId,Long productId);
    List<CartItemEntity> findByCartId(Long id);
}