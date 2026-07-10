package com.trueshade.service.impl;

import com.trueshade.dto.request.ReviewRequestDto;
import com.trueshade.dto.response.ReviewResponseDto;
import com.trueshade.entity.*;
import com.trueshade.exception.ResourceNotFoundException;
import com.trueshade.repository.*;
import com.trueshade.service.ReviewService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReviewServiceImpl implements ReviewService {

    private final ReviewRepository reviewRepository;
    private final UserRepository userRepository;
    private final ShadeRepository shadeRepository;
    private final QuestionRepository questionRepository;

    @Override
    @Transactional
    public ReviewResponseDto submitReview(ReviewRequestDto dto) {
        User user = userRepository.findById(dto.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + dto.getUserId()));

        Shade shade = shadeRepository.findById(dto.getShadeId())
                .orElseThrow(() -> new ResourceNotFoundException("Shade not found with id: " + dto.getShadeId()));

        Review review = Review.builder()
                .user(user)
                .shade(shade)
                .pros(dto.getPros())
                .cons(dto.getCons())
                .additionalThoughts(dto.getAdditionalThoughts())
                .bestSuitedFor(dto.getBestSuitedFor())
                .answers(new ArrayList<>())
                .images(new ArrayList<>())
                .build();

        if (dto.getAnswers() != null) {
            for (ReviewRequestDto.AnswerRequestDto answerDto : dto.getAnswers()) {
                Question question = questionRepository.findById(answerDto.getQuestionId())
                        .orElseThrow(() -> new ResourceNotFoundException(
                                "Question not found with id: " + answerDto.getQuestionId()
                        ));

                Answer answer = Answer.builder()
                        .review(review)
                        .question(question)
                        .answerValue(answerDto.getAnswerValue())
                        .build();
                review.getAnswers().add(answer);
            }
        }

        if (dto.getImages() != null) {
            for (ReviewRequestDto.ReviewImageRequestDto imageDto : dto.getImages()) {
                ReviewImage image = ReviewImage.builder()
                        .review(review)
                        .imageUrl(imageDto.getImageUrl())
                        .imageType(imageDto.getImageType())
                        .build();
                review.getImages().add(image);
            }
        }

        Review savedReview = reviewRepository.save(review);
        return mapToDto(savedReview);
    }

    @Override
    @Transactional(readOnly = true)
    public ReviewResponseDto getReviewById(Long id) {
        Review review = reviewRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Review not found with id: " + id));
        return mapToDto(review);
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getAllReviews(Long shadeId, Long productId, Long userId) {
        List<Review> reviews;

        if (shadeId != null) {
            reviews = getReviewsForShade(shadeId);
        } else if (productId != null) {
            reviews = getReviewsForProduct(productId);
        } else if (userId != null) {
            reviews = getReviewsForUser(userId);
        } else {
            reviews = reviewRepository.findAll();
        }

        return reviews.stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional(readOnly = true)
    public List<ReviewResponseDto> getReviewsByShade(Long shadeId) {
        return getReviewsForShade(shadeId).stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private List<Review> getReviewsForShade(Long shadeId) {
        if (!shadeRepository.existsById(shadeId)) {
            throw new ResourceNotFoundException("Shade not found with id: " + shadeId);
        }
        return reviewRepository.findByShadeId(shadeId);
    }

    private List<Review> getReviewsForProduct(Long productId) {
        return reviewRepository.findByShadeProductId(productId);
    }

    private List<Review> getReviewsForUser(Long userId) {
        if (!userRepository.existsById(userId)) {
            throw new ResourceNotFoundException("User not found with id: " + userId);
        }
        return reviewRepository.findByUserId(userId);
    }

    private ReviewResponseDto mapToDto(Review savedReview) {
        User user = savedReview.getUser();
        Shade shade = savedReview.getShade();
        Product product = shade.getProduct();
        Brand brand = product.getBrand();

        return ReviewResponseDto.builder()
                .id(savedReview.getId())
                .userId(user.getId())
                .userName(user.getName())
                .userSkinTone(user.getSkinTone())
                .userUndertone(user.getUndertone())
                .userLipPigmentation(user.getLipPigmentation())
                .userLipType(user.getLipType())
                .brandId(brand.getId())
                .brandName(brand.getName())
                .productId(product.getId())
                .productName(product.getName())
                .shadeId(shade.getId())
                .shadeName(shade.getName())
                .pros(savedReview.getPros())
                .cons(savedReview.getCons())
                .additionalThoughts(savedReview.getAdditionalThoughts())
                .bestSuitedFor(savedReview.getBestSuitedFor())
                .createdAt(savedReview.getCreatedAt())
                .answers(savedReview.getAnswers().stream()
                        .map(answer -> ReviewResponseDto.AnswerResponseDto.builder()
                                .questionText(answer.getQuestion().getQuestionText())
                                .answerValue(answer.getAnswerValue())
                                .build())
                        .collect(Collectors.toList()))
                .images(savedReview.getImages().stream()
                        .map(image -> ReviewResponseDto.ImageResponseDto.builder()
                                .imageUrl(image.getImageUrl())
                                .imageType(image.getImageType())
                                .build())
                        .collect(Collectors.toList()))
                .build();
    }
}
