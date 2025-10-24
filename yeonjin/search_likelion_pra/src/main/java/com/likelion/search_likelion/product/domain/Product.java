package com.likelion.search_likelion.product.domain;

import jakarta.persistence.*;
import lombok.AccessLevel;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Getter
@NoArgsConstructor(access = AccessLevel.PROTECTED)
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "product_id")
    private Long productId; // 상품 ID

    private String name; // 상품명
    private String description; // 상품 설명
    private int price; // 가격
    private LocalDate registeredAt; // 등록일

    @Enumerated(EnumType.STRING)
    @Column(length = 50)
    private ProductType productType; // 상품 카테고리 (예: CLOTHING, FOOD)

    @Builder
    private Product(String name, String description, int price, ProductType productType, LocalDate registeredAt) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.productType = productType;
        this.registeredAt = registeredAt;
    }
}