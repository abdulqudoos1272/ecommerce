package com.qudoos.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.PaymentEntity;
import java.util.Optional;

@Repository
public interface PaymentRepository extends JpaRepository<PaymentEntity,Long>{
    Optional<PaymentEntity> findByIdAndUserEmail(Long orderId,String email);
    Optional<PaymentEntity>findByOrderId(Long id);

    Optional<PaymentEntity> findByOrderIdAndOrderUserEmail(
            Long orderId, String email);
}
