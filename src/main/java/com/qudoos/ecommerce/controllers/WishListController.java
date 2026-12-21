package com.qudoos.ecommerce.controllers;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.qudoos.ecommerce.dtos.*;
import com.qudoos.ecommerce.services.WishListService;
import com.qudoos.ecommerce.utils.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/wishlist")
public class WishListController {

    private final WishListService wishListService;

    public WishListController(WishListService wishListService) {
        this.wishListService = wishListService;
    }

    @PostMapping("/toggle")
    public ResponseEntity<ApiResponse> toggle(@Valid @RequestBody ToggleWishlistReqDto toggleWishlistReqDto) throws Exception {
        String message = wishListService.toggle(toggleWishlistReqDto);
        return ResponseEntity.ok(new ApiResponse(true, message, null));
    }

    @GetMapping("/user")
    public ResponseEntity<ApiResponse> getWishList() {
        List<WishListResDto> wishList = wishListService.getWishList();
        return ResponseEntity.ok(new ApiResponse(true, "Your WishList", wishList));
    }
}