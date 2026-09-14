package com.qudoos.ecommerce.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.AddressEntity;
@Repository
public interface AddressRepository extends JpaRepository<AddressEntity,Long>{
    
}
