package com.trueshade.mapper;

import com.trueshade.dto.response.ProductResponseDto;
import com.trueshade.entity.Product;

public class ProductMapper {

    public static ProductResponseDto mapToDto(Product product) {
        return ProductResponseDto.builder()
                .id(product.getId())
                .name(product.getName())
                .category(product.getCategory())
                .description(product.getDescription())
                .brandId(product.getBrand().getId())
                .brandName(product.getBrand().getName())
                .build();
    }
}
