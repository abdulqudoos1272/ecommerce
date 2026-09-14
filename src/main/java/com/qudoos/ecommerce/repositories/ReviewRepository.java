package com.qudoos.ecommerce.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.ReviewEntity;

@Repository
public interface ReviewRepository extends JpaRepository<ReviewEntity,Long>{
    List<ReviewEntity> findByProductId(Long productId);
    List<ReviewEntity> findByUserId(Long userId);
    Optional<ReviewEntity> findByUserIdAndProductId(Long userId,Long productId);    
}
