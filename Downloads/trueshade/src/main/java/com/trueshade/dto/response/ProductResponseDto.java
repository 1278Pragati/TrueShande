package com.trueshade.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ProductResponseDto {
    private Long id;
    private String name;
    private String category;
    private String description;
    private Long brandId;
    private String brandName;
}
