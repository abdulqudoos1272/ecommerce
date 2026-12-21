package com.qudoos.ecommerce.repositories;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.AddressEntity;
@Repository
public interface AddressRepository extends JpaRepository<AddressEntity,Long>{

    List<AddressEntity> findByUserEmail(String email);
    Optional<AddressEntity> findByIdAndUserEmail(Long id, String email);

}
