package com.qudoos.ecommerce.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.qudoos.ecommerce.dtos.*;
import com.qudoos.ecommerce.entities.*;
import com.qudoos.ecommerce.repositories.*;

@Service
public class WishListService {

    private final WishListRepository wishListRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public WishListService(WishListRepository wishListRepository,
                            UserRepository userRepository,
                            ProductRepository productRepository) {
        this.wishListRepository = wishListRepository;
        this.userRepository = userRepository;
        this.productRepository = productRepository;
    }

    @Transactional
    public String toggle(ToggleWishlistReqDto toggleWishlistReqDto) throws Exception {

        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<WishListEntity> existingWishList = wishListRepository.findByUserEmailAndProductId(email,toggleWishlistReqDto.getProductId());

        if(existingWishList.isPresent()){
            wishListRepository.delete(existingWishList.get());

        return "Removed from Wishlist";
        }
        else{
            Optional<UserEntity> existingUser = userRepository.findByEmail(email);

        if (existingUser.isEmpty()) {
            throw new Exception("User does not exist");
        }

        Optional<ProductEntity> existingProduct = productRepository.findById(toggleWishlistReqDto.getProductId());

        if (existingProduct.isEmpty()) {
            throw new Exception("Product does not exist");
        }

        WishListEntity wishListEntity = new WishListEntity();

        wishListEntity.setUser(existingUser.get());
        wishListEntity.setProduct(existingProduct.get());

        wishListRepository.save(wishListEntity);

        return "Added to Wishlist";
    }
    }

    @Transactional(readOnly = true)
    public List<WishListResDto> getWishList() {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        List<WishListEntity> existingWishList=wishListRepository.findByUserEmail(email);
                return existingWishList.stream()
                .map(this::response)
                .collect(Collectors.toList());
    }

    private WishListResDto response(WishListEntity wishList) {
        WishListResDto wishListResDto = new WishListResDto();
        wishListResDto.setId(wishList.getId());
        wishListResDto.setUserId(wishList.getUser().getId());
        wishListResDto.setProductId(wishList.getProduct().getId());
        wishListResDto.setProductName(wishList.getProduct().getName());
        wishListResDto.setProductPrice(wishList.getProduct().getPrice());
        wishListResDto.setCreatedAt(wishList.getCreatedAt());
        return wishListResDto;
    }
}