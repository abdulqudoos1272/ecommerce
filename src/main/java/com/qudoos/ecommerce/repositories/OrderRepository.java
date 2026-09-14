package com.qudoos.ecommerce.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.OrderEntity;

@Repository
public interface OrderRepository extends JpaRepository<OrderEntity,Long>{

    List<OrderEntity> findByUserId(Long userId);
}
