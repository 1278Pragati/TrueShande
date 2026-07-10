package com.trueshade.controller;

import com.trueshade.dto.request.ReviewRequestDto;
import com.trueshade.dto.response.ReviewResponseDto;
import com.trueshade.service.ReviewService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/reviews")
@RequiredArgsConstructor
public class ReviewController {

    private final ReviewService reviewService;

    // POST http://localhost:8080/api/reviews
    @PostMapping
    public ResponseEntity<ReviewResponseDto> submitReview(@Valid @RequestBody ReviewRequestDto requestDto) {
        ReviewResponseDto responseDto = reviewService.submitReview(requestDto);
        return new ResponseEntity<>(responseDto, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ReviewResponseDto>> getReviews(
            @RequestParam(required = false) Long shadeId,
            @RequestParam(required = false) Long productId,
            @RequestParam(required = false) Long userId
    ) {
        return ResponseEntity.ok(reviewService.getAllReviews(shadeId, productId, userId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ReviewResponseDto> getReviewById(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewById(id));
    }
}
