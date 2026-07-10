package com.trueshade.service;

import com.trueshade.dto.request.ShadeRequestDto;
import com.trueshade.dto.response.ShadeResponseDto;
import com.trueshade.entity.Product;
import com.trueshade.entity.Shade;
import com.trueshade.exception.ResourceNotFoundException;
import com.trueshade.mapper.ShadeMapper;
import com.trueshade.repository.ProductRepository;
import com.trueshade.repository.ShadeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ShadeService {
    private final ShadeRepository shadeRepository;
    private final ProductRepository productRepository;

    public ShadeResponseDto createShade(ShadeRequestDto dto) {
        Product product = getProduct(dto.getProductId());

        Shade shade = Shade.builder()
                .name(dto.getName())
                .hexCode(dto.getHexCode())
                .description(dto.getDescription())
                .product(product)
                .build();

        return ShadeMapper.mapToDto(shadeRepository.save(shade));
    }

    public List<ShadeResponseDto> getAllShades(String query, Long productId) {
        List<Shade> shades;

        if (productId != null && query != null && !query.isBlank()) {
            shades = shadeRepository.findByProductIdAndNameContainingIgnoreCase(productId, query);
        } else if (productId != null) {
            shades = shadeRepository.findByProductId(productId);
        } else if (query != null && !query.isBlank()) {
            shades = shadeRepository.findByNameContainingIgnoreCase(query);
        } else {
            shades = shadeRepository.findAll();
        }

        return shades.stream()
                .map(ShadeMapper::mapToDto)
                .collect(Collectors.toList());
    }

    public List<ShadeResponseDto> getShadesByProduct(Long productId, String query) {
        getProduct(productId);
        return getAllShades(query, productId);
    }

    public ShadeResponseDto getShadeById(Long id) {
        return ShadeMapper.mapToDto(getShadeEntity(id));
    }

    public ShadeResponseDto updateShade(Long id, ShadeRequestDto dto) {
        Shade shade = getShadeEntity(id);
        Product product = getProduct(dto.getProductId());

        shade.setName(dto.getName());
        shade.setHexCode(dto.getHexCode());
        shade.setDescription(dto.getDescription());
        shade.setProduct(product);

        return ShadeMapper.mapToDto(shadeRepository.save(shade));
    }

    public void deleteShade(Long id) {
        Shade shade = getShadeEntity(id);
        shadeRepository.delete(shade);
    }

    private Shade getShadeEntity(Long id) {
        return shadeRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Shade not found with id: " + id));
    }

    private Product getProduct(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }
}
