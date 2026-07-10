package com.trueshade.service;

import com.trueshade.dto.request.BrandRequestDto;
import com.trueshade.dto.response.BrandResponseDto;
import java.util.List;

public interface BrandService {
    BrandResponseDto createBrand(BrandRequestDto dto);
    BrandResponseDto getBrandById(Long id);
    List<BrandResponseDto> getAllBrands(String query);
}
