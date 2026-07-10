package com.trueshade.repository;

import com.trueshade.entity.Shade;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ShadeRepository extends JpaRepository<Shade, Long> {
    List<Shade> findByProductId(Long productId);

    List<Shade> findByNameContainingIgnoreCase(String query);

    List<Shade> findByProductIdAndNameContainingIgnoreCase(Long productId, String query);
}
