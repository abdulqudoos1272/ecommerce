package com.qudoos.ecommerce.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.qudoos.ecommerce.dtos.CreateReviewReqDto;
import com.qudoos.ecommerce.dtos.ReviewResReqDto;
import com.qudoos.ecommerce.dtos.UpdateReviewReqDto;
import com.qudoos.ecommerce.services.ReviewService;
import com.qudoos.ecommerce.utils.ApiResponse;

import jakarta.validation.Valid;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.GetMapping;

@RestController
@RequestMapping("/api/review")
public class ReviewCotroller {
    private final ReviewService reviewService;
    public ReviewCotroller(ReviewService reviewService){
        this.reviewService=reviewService;
    }
    @PostMapping("")
    public ResponseEntity<ApiResponse> createReview(@Valid @RequestBody CreateReviewReqDto createReviewReqDto)throws Exception{
        ReviewResReqDto review=reviewService.createReview(createReviewReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Review created Sucessfully",review);
        return ResponseEntity.ok(apiResponse);
    
    }

    @GetMapping("product/{productId}")
    public ResponseEntity<ApiResponse> getReviewsByProductId(@PathVariable (name = "productId") Long productId)throws Exception{
        List<ReviewResReqDto> existingReviews=reviewService.getReviewsByProductId(productId);
        ApiResponse apiResponse=new ApiResponse(true,"Reviws against product id",existingReviews);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("user/{userId}")
    public ResponseEntity<ApiResponse> getReviewsByUserId(@PathVariable (name = "userId") Long userId)throws Exception{
        List<ReviewResReqDto> existingReviews=reviewService.getReviewsByUserId(userId);
        ApiResponse apiResponse=new ApiResponse(true,"Reviws against user id",existingReviews);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAllReviews()throws Exception{
        List<ReviewResReqDto> existingReviews=reviewService.getAllReviews();
        ApiResponse apiResponse=new ApiResponse(true,"All Reviews",existingReviews);
        return ResponseEntity.ok(apiResponse);
    }
    

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> updateReview(@Valid @RequestBody UpdateReviewReqDto updateReviewReqDto) throws Exception{
        ReviewResReqDto updatedReview=reviewService.updateReview(updateReviewReqDto);
        ApiResponse apiResponse=new ApiResponse(true,"Review Updated Sucessfully",updatedReview);
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable (name="id") Long id)throws Exception{
        reviewService.delete(id);
        ApiResponse apiResponse=new ApiResponse(true,"Review Deleted Sucessfully",null);
        return ResponseEntity.ok(apiResponse);
    }
}
