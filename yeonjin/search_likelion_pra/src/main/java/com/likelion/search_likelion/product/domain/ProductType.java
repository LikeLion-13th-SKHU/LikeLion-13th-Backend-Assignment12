package com.likelion.search_likelion.product.domain;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import com.likelion.search_likelion.exception.CustomException;
import com.likelion.search_likelion.exception.status.ErrorStatus;

public enum ProductType {
    CLOTHING("의류"),
    FOOD("식품"),
    ELECTRONICS("가전"),
    BOOK("도서");

    private final String label;

    ProductType(String label){
        this.label = label;
    }

    @JsonCreator
    public static ProductType from(String input) {
        if (input == null || input.trim().isEmpty()) {
            return null;
        }

        String trimmed = input.trim();

        for (ProductType type : values()) {
            // ENUM 상수 이름 또는 한글 라벨로 대소문자 구분 없이 비교
            if (type.name().equalsIgnoreCase(trimmed) || type.label.equalsIgnoreCase(trimmed)) {
                return type;
            }
        }

        // 잘못된 입력은 예외로 처리
        throw new CustomException(ErrorStatus.INVALID_PARAMETER,
                "유효하지 않은 상품 카테고리 값입니다: " + input);
    }

    @JsonValue
    public String toJson(){
        return this.label;
    }
}