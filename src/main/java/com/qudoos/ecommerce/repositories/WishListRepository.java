package com.qudoos.ecommerce.repositories;
import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.qudoos.ecommerce.entities.WishListEntity;

@Repository
public interface WishListRepository extends JpaRepository<WishListEntity, Long> {
    List<WishListEntity> findByUserId(Long userId);
    Optional<WishListEntity> findByUserIdAndProductId(Long userId, Long productId);

    List<WishListEntity> findByUserEmail(String email);

    Optional<WishListEntity>findByUserEmailAndProductId(String email,Long id);
}