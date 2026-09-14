package com.qudoos.ecommerce.services;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import com.qudoos.ecommerce.dtos.*;
import com.qudoos.ecommerce.entities.*;
import com.qudoos.ecommerce.repositories.*;

@Component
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

    public String toggle(ToggleWishlistReqDto toggleWishlistReqDto) throws Exception {
        Optional<UserEntity> user = userRepository.findById(toggleWishlistReqDto.getUserId());
        if(user.isEmpty()){
            throw new Exception("User not Exists");
        }

        Optional<ProductEntity> product = productRepository.findById(toggleWishlistReqDto.getProductId());
        if(product.isEmpty()){
            throw new Exception("Product not Exists");
        }

        Optional<WishListEntity> existing = wishListRepository.findByUserIdAndProductId(toggleWishlistReqDto.getUserId(), toggleWishlistReqDto.getProductId());

        if (existing.isPresent()) {
            wishListRepository.deleteById(existing.get().getId());
            return "Removed from Wishlist";
        }
        else {
            WishListEntity wishList = new WishListEntity();
            wishList.setUser(user.get());
            wishList.setProduct(product.get());
            wishListRepository.save(wishList);
            return "Added to Wishlist";
        }
    }

    public List<WishListResDto> getWishListByUserId(Long userId) {
        List<WishListEntity> existingWishList=wishListRepository.findByUserId(userId);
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