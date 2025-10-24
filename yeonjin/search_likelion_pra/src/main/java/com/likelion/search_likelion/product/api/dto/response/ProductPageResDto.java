package com.likelion.search_likelion.product.api.dto.response;

import com.likelion.search_likelion.global.api.dto.response.PaginationDto;
import java.util.List;

// 페이지네이션이 적용된 상품 목록 응답 DTO
public record ProductPageResDto(
        List<ProductSummaryResDto> products,
        PaginationDto pagination
) {
}
