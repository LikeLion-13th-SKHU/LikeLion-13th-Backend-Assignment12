package com.likelion.search_likelion.product.api.dto.request;

import com.likelion.search_likelion.product.domain.ProductType;

import java.time.LocalDate;

// 상품 저장 요청 DTO
public record ProductSaveReqDto(

        ProductType productType,

        String name,

        String description,

        int price,

        LocalDate registeredAt
) {
}