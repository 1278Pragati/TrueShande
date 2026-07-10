package com.trueshade.service;

import com.trueshade.dto.request.ReviewRequestDto;
import com.trueshade.dto.response.ReviewResponseDto;

import java.util.List;

public interface ReviewService {
    ReviewResponseDto submitReview(ReviewRequestDto requestDto);
    ReviewResponseDto getReviewById(Long id);
    List<ReviewResponseDto> getAllReviews(Long shadeId, Long productId, Long userId);
    List<ReviewResponseDto> getReviewsByShade(Long shadeId);
}
