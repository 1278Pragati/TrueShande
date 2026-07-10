package com.trueshade.controller;

import com.trueshade.dto.request.ShadeRequestDto;
import com.trueshade.dto.response.ReviewResponseDto;
import com.trueshade.dto.response.ShadeResponseDto;
import com.trueshade.service.ReviewService;
import com.trueshade.service.ShadeService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shades")
@RequiredArgsConstructor
public class ShadeController {
    private final ShadeService shadeService;
    private final ReviewService reviewService;

    @PostMapping
    public ResponseEntity<ShadeResponseDto> createShade(@Valid @RequestBody ShadeRequestDto requestDto) {
        return new ResponseEntity<>(shadeService.createShade(requestDto), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ShadeResponseDto>> getAllShades(
            @RequestParam(required = false) String query,
            @RequestParam(required = false) Long productId
    ) {
        return ResponseEntity.ok(shadeService.getAllShades(query, productId));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ShadeResponseDto> getShadeById(@PathVariable Long id) {
        return ResponseEntity.ok(shadeService.getShadeById(id));
    }

    @GetMapping("/{id}/reviews")
    public ResponseEntity<List<ReviewResponseDto>> getReviewsByShade(@PathVariable Long id) {
        return ResponseEntity.ok(reviewService.getReviewsByShade(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ShadeResponseDto> updateShade(
            @PathVariable Long id,
            @Valid @RequestBody ShadeRequestDto requestDto
    ) {
        return ResponseEntity.ok(shadeService.updateShade(id, requestDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShade(@PathVariable Long id) {
        shadeService.deleteShade(id);
        return ResponseEntity.noContent().build();
    }
}
