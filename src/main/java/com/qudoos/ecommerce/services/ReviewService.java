package com.qudoos.ecommerce.services;

import com.qudoos.ecommerce.advices.globalExceptionHandler;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.qudoos.ecommerce.dtos.CreateReviewReqDto;
import com.qudoos.ecommerce.dtos.ReviewResReqDto;
import com.qudoos.ecommerce.dtos.UpdateReviewReqDto;
import com.qudoos.ecommerce.entities.ProductEntity;
import com.qudoos.ecommerce.entities.ReviewEntity;
import com.qudoos.ecommerce.entities.UserEntity;
import com.qudoos.ecommerce.repositories.ProductRepository;
import com.qudoos.ecommerce.repositories.ReviewRepository;
import com.qudoos.ecommerce.repositories.UserRepository;

@Component
public class ReviewService {
     private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ProductRepository productRepository;

    public ReviewService(ReviewRepository reviewRepository,UserRepository userRepository,ProductRepository productRepository, globalExceptionHandler globalExceptionHandler){
        this.reviewRepository=reviewRepository;
        this.userRepository=userRepository;
        this.productRepository=productRepository;
        }  

    public ReviewResReqDto createReview(CreateReviewReqDto createReviewReqDto)throws Exception{
        Optional<UserEntity> user=userRepository.findById(createReviewReqDto.getUserId());
        if(user.isEmpty()){
            throw new Exception("User not Exists");
        }
        Optional<ProductEntity> product=productRepository.findById(createReviewReqDto.getProductId());
        if(product.isEmpty()){
            throw new Exception("Product not Exists");
        }

        Optional<ReviewEntity> existingReview=reviewRepository.findByUserIdAndProductId(createReviewReqDto.getUserId(), createReviewReqDto.getProductId());
        if(existingReview.isPresent()){
            throw new Exception("Review Already Exists");
        }

        ReviewEntity reviewEntity=new ReviewEntity();
        reviewEntity.setUser(user.get());
        reviewEntity.setProduct(product.get());
        reviewEntity.setRating(createReviewReqDto.getRating());
        reviewEntity.setComment(createReviewReqDto.getComment());
        reviewEntity=reviewRepository.save(reviewEntity);
        return response(reviewEntity);
    }

    public ReviewResReqDto updateReview(UpdateReviewReqDto updateReviewReqDto)throws Exception{
        Optional<ReviewEntity> existingReview=reviewRepository.findById(updateReviewReqDto.getId());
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

    public List<ReviewResReqDto> getReviewsByUserId(Long userId)throws Exception{
        Optional<UserEntity> user=userRepository.findById(userId);
        if(user.isEmpty()){
            throw new Exception("User not Exists");
        }
        List<ReviewEntity> existingReview=reviewRepository.findByUserId(userId);
        return existingReview.stream().map(this::response).collect(Collectors.toList());
    }

    public void delete(Long id) throws Exception{
        Optional<ReviewEntity> existingReview=reviewRepository.findById(id);
        if(existingReview.isEmpty()){
            throw new Exception("Review not Exists");
        }
        else{
            reviewRepository.deleteById(id);
            return;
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