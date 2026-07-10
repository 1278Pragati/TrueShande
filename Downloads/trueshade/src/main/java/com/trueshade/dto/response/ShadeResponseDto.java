package com.trueshade.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Builder
public class ShadeResponseDto {
    private Long id;
    private String name;
    private String hexCode;
    private String description;
    private Long productId;
    private String productName;
    private Long brandId;
    private String brandName;
}
