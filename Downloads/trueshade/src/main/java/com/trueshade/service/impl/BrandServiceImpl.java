package com.trueshade.service.impl;

import com.trueshade.dto.request.BrandRequestDto;
import com.trueshade.dto.response.BrandResponseDto;
import com.trueshade.entity.Brand;
import com.trueshade.exception.ResourceNotFoundException;
import com.trueshade.mapper.BrandMapper;
import com.trueshade.repository.BrandRepository;
import com.trueshade.service.BrandService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BrandServiceImpl implements BrandService {

    private final BrandRepository brandRepository;

    @Override
    @Transactional
    public BrandResponseDto createBrand(BrandRequestDto dto) {
        if (brandRepository.existsByName(dto.getName())) {
            throw new RuntimeException("Brand already exists!"); // We will handle this gracefully in Phase 6
        }

        Brand brand = BrandMapper.mapToEntity(dto);
        Brand savedBrand = brandRepository.save(brand);
        return BrandMapper.mapToDto(savedBrand);
    }

    @Override
    public BrandResponseDto getBrandById(Long id) {
        Brand brand = brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found with id: " + id));
        return BrandMapper.mapToDto(brand);
    }

    @Override
    public List<BrandResponseDto> getAllBrands(String query) {
        List<Brand> brands = query == null || query.isBlank()
                ? brandRepository.findAll()
                : brandRepository.findByNameContainingIgnoreCase(query);

        return brands.stream()
                .map(BrandMapper::mapToDto)
                .collect(Collectors.toList());
    }
}
