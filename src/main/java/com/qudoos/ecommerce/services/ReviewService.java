package com.qudoos.ecommerce.services;

import com.qudoos.ecommerce.advices.globalExceptionHandler;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.qudoos.ecommerce.dtos.CreateReviewReqDto;
import com.qudoos.ecommerce.dtos.ReviewResReqDto;
import com.qudoos.ecommerce.dtos.UpdateReviewReqDto;
import com.qudoos.ecommerce.entities.ProductEntity;
import com.qudoos.ecommerce.entities.ReviewEntity;
import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.repositories.ProductRepository;
import com.qudoos.ecommerce.repositories.ReviewRepository;
import com.qudoos.ecommerce.repositories.UserRepository;

import jakarta.transaction.Transactional;

@Service
public class ReviewService {
     private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public ReviewService(ReviewRepository reviewRepository,UserRepository userRepository,ProductRepository productRepository, globalExceptionHandler globalExceptionHandler){
        this.reviewRepository=reviewRepository;
        this.userRepository=userRepository;
        this.productRepository=productRepository;
        }  

    @Transactional
    public ReviewResReqDto createReview(CreateReviewReqDto createReviewReqDto) throws Exception {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ReviewEntity> existingReview = reviewRepository.findByUserEmailAndProductId(email, createReviewReqDto.getProductId());
        if (existingReview.isPresent()) {
            throw new Exception("Review Already Exists");
        }
        Optional<UserEntity> user = userRepository.findByEmail(email);
        if (user.isEmpty()) {
            throw new Exception("User not Exists");
        }
        Optional<ProductEntity> product = productRepository.findById(createReviewReqDto.getProductId());
        if (product.isEmpty()) {
            throw new Exception("Product not Exists");
        }
        ReviewEntity reviewEntity = new ReviewEntity();

        reviewEntity.setUser(user.get());
        reviewEntity.setProduct(product.get());
        reviewEntity.setRating(createReviewReqDto.getRating());
        reviewEntity.setComment(createReviewReqDto.getComment());

        reviewEntity = reviewRepository.save(reviewEntity);

        return response(reviewEntity);
    }

    public ReviewResReqDto updateReview(UpdateReviewReqDto updateReviewReqDto)throws Exception{
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ReviewEntity> existingReview=reviewRepository.findByIdAndUserEmail(updateReviewReqDto.getId(), email);
        if(existingReview.isEmpty()){
            throw new Exception("Review not Exists");
        }
        else{
            ReviewEntity reviewEntity=existingReview.get();
            reviewEntity.setRating(updateReviewReqDto.getRating());
            reviewEntity.setComment(updateReviewReqDto.getComment());
            reviewEntity=reviewRepository.save(reviewEntity);
            return response(reviewEntity);
        }
    }

    public List<ReviewResReqDto> getAllReviews(){
        List<ReviewEntity> existingReviews=reviewRepository.findAll();
        return existingReviews.stream().map(this::response).collect(Collectors.toList());
    }

    public List<ReviewResReqDto> getReviewsByProductId(Long productId)throws Exception{
        Optional<ProductEntity> product=productRepository.findById(productId);
        if(product.isEmpty()){
            throw new Exception("Product not Exists");
        }
        List<ReviewEntity> existingReviews=reviewRepository.findByProductId(productId);
        return existingReviews.stream().map(this::response).collect(Collectors.toList());
    }

    @org.springframework.transaction.annotation.Transactional(readOnly = true)
    public List<ReviewResReqDto> getMyReviews()throws Exception{
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        List<ReviewEntity> existingReviews =reviewRepository.findByUserEmail(email);
        return existingReviews.stream().map(this::response).collect(Collectors.toList());
    }

    @Transactional
    public void delete(Long id) throws Exception {
        String email = SecurityContextHolder.getContext().getAuthentication().getName();
        Optional<ReviewEntity> existingReview = reviewRepository.findByIdAndUserEmail(id, email);
        if (existingReview.isEmpty()) {
            throw new Exception("Review not Exists");
        }
        else {
            reviewRepository.delete(existingReview.get());
        }
    }

    private ReviewResReqDto response(ReviewEntity reviewEntity){
        ReviewResReqDto review=new ReviewResReqDto();
        review.setId(reviewEntity.getId());
        review.setUserId(reviewEntity.getUser().getId());
        review.setUserFirstName(reviewEntity.getUser().getFirstName());
        review.setProductId(reviewEntity.getProduct().getId());
        review.setRating(reviewEntity.getRating());
        review.setComment(reviewEntity.getComment());
        review.setCreatedAt(reviewEntity.getCreatedAt());
        return review;
    }
}