package com.likelion.search_likelion.product.application;

import com.likelion.search_likelion.exception.CustomException;
import com.likelion.search_likelion.exception.Response;
import com.likelion.search_likelion.exception.status.ErrorStatus;
import com.likelion.search_likelion.exception.status.SuccessStatus;
import com.likelion.search_likelion.product.api.dto.request.ProductSaveReqDto;
import com.likelion.search_likelion.product.api.dto.response.ProductInfoResDto;
import com.likelion.search_likelion.product.api.dto.response.ProductSummaryResDto;
import com.likelion.search_likelion.product.domain.Product;
import com.likelion.search_likelion.product.domain.ProductType;
import com.likelion.search_likelion.product.domain.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;

    /**
     * C: 상품을 저장합니다.
     */
    @Transactional
    public Response<Long> productSave(ProductSaveReqDto requestDto) {
        if(requestDto.productType() == null){
            throw new CustomException(ErrorStatus.PRODUCT_CREATE_FAILED, "상품 카테고리가 누락되었습니다.");
        }

        Product product = Product.builder()
                .name(requestDto.name())
                .description(requestDto.description())
                .price(requestDto.price())
                .registeredAt(LocalDate.now())
                .productType(requestDto.productType())
                .build();
        productRepository.save(product);
        // SuccessStatus.PRODUCT_CREATED가 없다고 가정하고 POST_CREATED 재사용
        return Response.success(SuccessStatus.POST_CREATED, product.getProductId());
    }

    /**
     * R: ProductId로 상품 상세를 조회합니다.
     */
    public ProductInfoResDto getProductById(Long productId) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new CustomException(ErrorStatus.POST_NOT_FOUND, "상품을 찾을 수 없습니다.")); // POST_NOT_FOUND 재사용

        return ProductInfoResDto.from(product);
    }

    /**
     * R: 키워드 및 카테고리 조건으로 상품을 검색하고 페이징 처리된 결과를 반환합니다.
     */
    public Page<ProductSummaryResDto> searchProducts(String keyword, ProductType productType, Pageable pageable) {
        // Repository의 findKeywordAndType 메서드를 호출하여 검색 및 페이징 처리
        Page<Product> allProducts = productRepository.findKeywordAndType(keyword, productType, pageable);

        // Entity를 DTO로 매핑하여 반환
        return allProducts.map(ProductSummaryResDto::from);
    }
}
