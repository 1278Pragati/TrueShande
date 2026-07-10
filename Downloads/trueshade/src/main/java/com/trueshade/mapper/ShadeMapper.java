package com.trueshade.mapper;

import com.trueshade.dto.response.ShadeResponseDto;
import com.trueshade.entity.Shade;

public class ShadeMapper {

    public static ShadeResponseDto mapToDto(Shade shade) {
        return ShadeResponseDto.builder()
                .id(shade.getId())
                .name(shade.getName())
                .hexCode(shade.getHexCode())
                .description(shade.getDescription())
                .productId(shade.getProduct().getId())
                .productName(shade.getProduct().getName())
                .brandId(shade.getProduct().getBrand().getId())
                .brandName(shade.getProduct().getBrand().getName())
                .build();
    }
}
