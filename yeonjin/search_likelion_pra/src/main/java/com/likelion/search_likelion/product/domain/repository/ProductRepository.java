package com.likelion.search_likelion.product.domain.repository;

import com.likelion.search_likelion.product.domain.Product;
import com.likelion.search_likelion.product.domain.ProductType;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * 키워드(상품명 또는 설명) 및 카테고리로 상품을 검색하고 페이징 처리합니다.
     * 키워드나 카테고리가 null 또는 빈 값일 경우 해당 조건을 무시합니다.
     */
    @Query("SELECT p FROM Product p WHERE " +
            "(:keyword IS NULL OR :keyword = '' OR LOWER(p.name) LIKE LOWER(CONCAT('%', :keyword, '%')) " +
            "OR LOWER(p.description) LIKE LOWER(CONCAT('%', :keyword, '%'))) AND " +
            "(:productType IS NULL OR p.productType = :productType)")
    Page<Product> findKeywordAndType(@Param("keyword") String keyword,
                                     @Param("productType") ProductType productType, Pageable pageable);
}