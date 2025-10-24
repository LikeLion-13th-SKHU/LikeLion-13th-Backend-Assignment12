package com.likelion.search_likelion.product.api;

import com.likelion.search_likelion.exception.Response;
import com.likelion.search_likelion.exception.status.SuccessStatus;
import com.likelion.search_likelion.global.api.dto.response.PaginationDto;
import com.likelion.search_likelion.product.api.dto.request.ProductSaveReqDto;
import com.likelion.search_likelion.product.api.dto.response.ProductInfoResDto;
import com.likelion.search_likelion.product.api.dto.response.ProductPageResDto;
import com.likelion.search_likelion.product.api.dto.response.ProductSummaryResDto;
import com.likelion.search_likelion.product.application.ProductService;
import com.likelion.search_likelion.product.domain.ProductType;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    //상품생성
    @PostMapping(value = "/save")
    public ResponseEntity<Response<Long>> productSave(@RequestBody ProductSaveReqDto requestDto) {
        // PostService에서 사용한 SuccessStatus.POST_CREATED 재사용
        Response<Long> response = productService.productSave(requestDto);
        return ResponseEntity
                .status(SuccessStatus.POST_CREATED.getStatus())
                .body(response);
    }

    //R: 상품 상세 조회
    @GetMapping("/{productId}")
    public Response<ProductInfoResDto> productFindById(@PathVariable("productId") Long productId) {
        ProductInfoResDto productInfoResponseDto = productService.getProductById(productId);
        // PostService에서 사용한 SuccessStatus.POST_SUCCESS 재사용
        return Response.success(SuccessStatus.POST_SUCCESS, productInfoResponseDto);
    }

    //: 상품 전체 조회 (검색 기능 포함 및 페이징)
    @GetMapping
    public Response<ProductPageResDto> productFindAll(
            @RequestParam(required = false) String keyword,
            @RequestParam(required = false) String productType,
            @PageableDefault(size = 10, sort = "registeredAt", direction = Sort.Direction.DESC) Pageable pageable) {

        // 문자열로 받은 productType을 Enum 형식으로 변환 (Category.from과 유사)
        ProductType productTypeEnum = ProductType.from(productType);

        // Service 호출하여 검색 및 페이징 처리된 DTO 목록을 받음
        Page<ProductSummaryResDto> productPageDto = productService.searchProducts(keyword, productTypeEnum, pageable);

        // PaginationDto 생성 (클라이언트에게 페이지 정보를 제공)
        PaginationDto paginationDto = new PaginationDto(
                productPageDto.getNumber() + 1,
                productPageDto.getTotalPages(),
                productPageDto.getTotalElements(),
                productPageDto.getSize()
        );

        // 게시글 리스트와 페이지네이션 정보를 합친 최종 응답 DTO
        ProductPageResDto productPageResponseDto = new ProductPageResDto(productPageDto.getContent(), paginationDto);
        // PostService에서 사용한 SuccessStatus.POST_SUCCESS 재사용
        return Response.success(SuccessStatus.POST_SUCCESS, productPageResponseDto);
    }
}
