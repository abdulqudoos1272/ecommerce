package com.qudoos.ecommerce.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.qudoos.ecommerce.entities.RoleEntity;

@Repository
public interface RoleRepository extends JpaRepository<RoleEntity,Long>{

    Optional<RoleEntity> findByName(String name);
    
}
