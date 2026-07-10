package com.trueshade.repository;

import com.trueshade.entity.Review;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ReviewRepository extends JpaRepository<Review, Long> {
    List<Review> findByShadeId(Long shadeId);

    List<Review> findByUserId(Long userId);

    List<Review> findByShadeProductId(Long productId);
}
