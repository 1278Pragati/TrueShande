package com.trueshade.repository;

import com.trueshade.entity.Brand;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BrandRepository extends JpaRepository<Brand, Long> {
    boolean existsByName(String name);

    List<Brand> findByNameContainingIgnoreCase(String query);
}
