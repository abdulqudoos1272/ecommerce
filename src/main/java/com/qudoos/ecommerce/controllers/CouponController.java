package com.qudoos.ecommerce.controllers;

import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.qudoos.ecommerce.dtos.*;
import com.qudoos.ecommerce.services.CouponService;
import com.qudoos.ecommerce.utils.ApiResponse;
import jakarta.validation.Valid;

@RestController
@RequestMapping("api/coupon")
public class CouponController {

    private final CouponService couponService;

    public CouponController(CouponService couponService) {
        this.couponService = couponService;
    }

    @PostMapping("")
    public ResponseEntity<ApiResponse> create(@Valid @RequestBody CreateCouponReqDto createCouponReqDto) throws Exception {
        CouponResReqDto coupon = couponService.create(createCouponReqDto);
        ApiResponse apiResponse=new ApiResponse(true, "Coupon Created Successfully", coupon);
        return ResponseEntity.ok(apiResponse);
    }

    @GetMapping("")
    public ResponseEntity<ApiResponse> getAll() {
        List<CouponResReqDto> coupons = couponService.getAll();
        ApiResponse apiResponse=new ApiResponse(true, "Available Coupons", coupons);
        return ResponseEntity.ok(apiResponse);
        }

    @PutMapping("/update")
    public ResponseEntity<ApiResponse> update(@Valid @RequestBody UpdateCouponReqDto updateCouponReqDto) throws Exception {
        CouponResReqDto updated = couponService.update(updateCouponReqDto);
        ApiResponse apiResponse=new ApiResponse(true, "Coupon Updated Successfully", updated);
        return ResponseEntity.ok(apiResponse);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse> delete(@PathVariable Long id) throws Exception {
        couponService.delete(id);
        ApiResponse apiResponse=new ApiResponse(true, "Coupon Deleted Successfully", null);
        return ResponseEntity.ok(apiResponse);
    }
}