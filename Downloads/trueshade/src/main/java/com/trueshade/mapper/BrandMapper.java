package com.trueshade.mapper;

import com.trueshade.dto.request.BrandRequestDto;
import com.trueshade.dto.response.BrandResponseDto;
import com.trueshade.entity.Brand;

public class BrandMapper {

    // Convert DTO to Entity (For Saving)
    public static Brand mapToEntity(BrandRequestDto dto) {
        return Brand.builder()
                .name(dto.getName())
                .description(dto.getDescription())
                .build();
    }

    // Convert Entity to DTO (For Sending out)
    public static BrandResponseDto mapToDto(Brand brand) {
        return BrandResponseDto.builder()
                .id(brand.getId())
                .name(brand.getName())
                .description(brand.getDescription())
                .createdAt(brand.getCreatedAt())
                .build();
    }
}