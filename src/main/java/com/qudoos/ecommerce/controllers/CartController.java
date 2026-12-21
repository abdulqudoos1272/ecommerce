package com.qudoos.ecommerce.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.qudoos.ecommerce.dtos.CartItemResReqDto;
import com.qudoos.ecommerce.dtos.CartResReqDto;
import com.qudoos.ecommerce.dtos.CreateCartItemReqDto;
import com.qudoos.ecommerce.dtos.UpdateCartItemReqDto;
import com.qudoos.ecommerce.services.CartItemService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("api/cart")
public class CartController {
    private final CartItemService cartItemService;
    
    public CartController(CartItemService cartItemService){
        this.cartItemService=cartItemService;

    }
    @PostMapping("/item")
    public ResponseEntity<ApiResponse> addToCart(@Valid @RequestBody CreateCartItemReqDto createCartItemReqDto) throws Exception{
        CartItemResReqDto cartItemResReqDto=cartItemService.addToCart(createCartItemReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Add to cart Sucessfully",cartItemResReqDto);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getCart()throws Exception{
        CartResReqDto cartResReqDto=cartItemService.getCart();
        ApiResponse apiResponse=new ApiResponse(true,"Cart Against UserId you enter",cartResReqDto);
        return ResponseEntity.ok(apiResponse);
    }

    @PutMapping("/item/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateCartItemReqDto updateCartItemReqDto) throws Exception{
        CartItemResReqDto cartItemResReqDto=cartItemService.update(updateCartItemReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Updated Sucessfully",cartItemResReqDto);
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/item")
    public ResponseEntity<ApiResponse> delete(@RequestParam("id") Long id)throws Exception{
        cartItemService.delete(id);
        ApiResponse apiResponse=new ApiResponse(true,"Cartitem removed sucessfully",null);
        return ResponseEntity.ok(apiResponse);
        
    }
}