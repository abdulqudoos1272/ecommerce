package com.qudoos.ecommerce.services;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Component;

import com.qudoos.ecommerce.dtos.*;
import com.qudoos.ecommerce.entities.CouponEntity;
import com.qudoos.ecommerce.repositories.CouponRepository;

@Component
public class CouponService {

    private final CouponRepository couponRepository;

    public CouponService(CouponRepository couponRepository) {
        this.couponRepository = couponRepository;
    }

    public CouponResReqDto create(CreateCouponReqDto createCouponReqDto) throws Exception {
        Optional<CouponEntity> existing = couponRepository.findByCode(createCouponReqDto.getCode());
        if (existing.isPresent()) {
            throw new Exception("Coupon code already exists");
        }

        CouponEntity coupon = new CouponEntity();
        coupon.setCode(createCouponReqDto.getCode().toUpperCase());
        coupon.setDiscountPercentage(createCouponReqDto.getDiscountPercentage());
        coupon.setExpiryDate(createCouponReqDto.getExpiryDate());
        coupon.setActive(true);

        coupon = couponRepository.save(coupon);
        return response(coupon);
    }

    public List<CouponResReqDto> getAll() {
        return couponRepository.findAll()
                .stream()
                .map(this::response)
                .collect(Collectors.toList());
    }

    public CouponResReqDto update(UpdateCouponReqDto updateCouponReqDto) throws Exception {
        CouponEntity coupon = couponRepository.findById(updateCouponReqDto.getId())
                .orElseThrow(() -> new Exception("Coupon Cannot Exists"));

        coupon.setDiscountPercentage(updateCouponReqDto.getDiscountPercentage());
        coupon.setExpiryDate(updateCouponReqDto.getExpiryDate());
        coupon.setActive(updateCouponReqDto.getActive());

        coupon = couponRepository.save(coupon);
        return response(coupon);
    }

    public void delete(Long id) throws Exception {
        if (couponRepository.findById(id).isEmpty()) {
            throw new Exception("Coupon Cannot Exists");
        }
        couponRepository.deleteById(id);
    }

    public Double validateAndGetDiscount(String code) throws Exception {
        CouponEntity coupon = couponRepository.findByCode(code.toUpperCase())
                .orElseThrow(() -> new Exception("Invalid coupon code"));

        if (!coupon.getActive()) {
            throw new Exception("This coupon is no longer active");
        }

        if (coupon.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new Exception("This coupon has expired");
        }

        return coupon.getDiscountPercentage();
    }

    private CouponResReqDto response(CouponEntity coupon) {
        CouponResReqDto dto = new CouponResReqDto();
        dto.setId(coupon.getId());
        dto.setCode(coupon.getCode());
        dto.setDiscountPercentage(coupon.getDiscountPercentage());
        dto.setExpiryDate(coupon.getExpiryDate());
        dto.setActive(coupon.getActive());
        dto.setCreatedAt(coupon.getCreatedAt());
        return dto;
    }
}