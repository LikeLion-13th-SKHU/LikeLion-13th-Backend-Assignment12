package com.likelion.search_likelion.product.api.dto.response;

import com.likelion.search_likelion.product.domain.Product;
import com.likelion.search_likelion.product.domain.ProductType;
import lombok.Builder;

import java.time.LocalDate;

// 상품 요약 정보 응답 DTO (검색 결과 리스트에 사용)
@Builder
public record ProductSummaryResDto(

        Long productId,

        String name,

        int price,

        ProductType productType,

        LocalDate registeredAt
) {
    public static ProductSummaryResDto from(Product product) {
        return ProductSummaryResDto.builder()
                .productId(product.getProductId())
                .name(product.getName())
                .price(product.getPrice())
                .productType(product.getProductType())
                .registeredAt(product.getRegisteredAt())
                .build();
    }
}
