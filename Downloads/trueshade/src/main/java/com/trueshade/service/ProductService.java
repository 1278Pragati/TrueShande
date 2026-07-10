package com.trueshade.service;

import com.trueshade.dto.request.ProductRequestDto;
import com.trueshade.dto.response.ProductResponseDto;
import com.trueshade.entity.Brand;
import com.trueshade.entity.Product;
import com.trueshade.exception.ResourceNotFoundException;
import com.trueshade.mapper.ProductMapper;
import com.trueshade.repository.BrandRepository;
import com.trueshade.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final BrandRepository brandRepository;

    public ProductResponseDto createProduct(ProductRequestDto dto) {
        Brand brand = getBrand(dto.getBrandId());

        Product product = Product.builder()
                .name(dto.getName())
                .category(dto.getCategory())
                .description(dto.getDescription())
                .brand(brand)
                .build();

        return ProductMapper.mapToDto(productRepository.save(product));
    }

    public List<ProductResponseDto> getAllProducts(String query, Long brandId) {
        List<Product> products;

        if (brandId != null && query != null && !query.isBlank()) {
            products = productRepository.searchByBrand(brandId, query);
        } else if (brandId != null) {
            products = productRepository.findByBrandId(brandId);
        } else if (query != null && !query.isBlank()) {
            products = productRepository.search(query);
        } else {
            products = productRepository.findAll();
        }

        return products.stream()
                .map(ProductMapper::mapToDto)
                .collect(Collectors.toList());
    }

    public ProductResponseDto getProductById(Long id) {
        return ProductMapper.mapToDto(getProductEntity(id));
    }

    public ProductResponseDto updateProduct(Long id, ProductRequestDto dto) {
        Product product = getProductEntity(id);
        Brand brand = getBrand(dto.getBrandId());

        product.setName(dto.getName());
        product.setCategory(dto.getCategory());
        product.setDescription(dto.getDescription());
        product.setBrand(brand);

        return ProductMapper.mapToDto(productRepository.save(product));
    }

    public void deleteProduct(Long id) {
        Product product = getProductEntity(id);
        productRepository.delete(product);
    }

    private Product getProductEntity(Long id) {
        return productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Product not found with id: " + id));
    }

    private Brand getBrand(Long id) {
        return brandRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Brand not found with id: " + id));
    }
}
