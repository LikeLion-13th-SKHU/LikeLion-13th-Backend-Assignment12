package com.likelion.search_likelion.product.api.dto.response;

import com.likelion.search_likelion.product.domain.Product;
import com.likelion.search_likelion.product.domain.ProductType;
import lombok.Builder;

import java.time.LocalDate;

// 상품 상세 조회 응답 DTO
@Builder
public record ProductInfoResDto(

        String name,

        String description,

        int price,

        ProductType productType,

        LocalDate registeredAt

) {
    public static ProductInfoResDto from(Product product) {
        return ProductInfoResDto.builder()
                .name(product.getName())
                .description(product.getDescription())
                .price(product.getPrice())
                .productType(product.getProductType())
                .registeredAt(product.getRegisteredAt())
                .build();
    }
}
