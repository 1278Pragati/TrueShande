package com.trueshade.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.List;

@Getter
@Setter
@Builder
public class ReviewResponseDto {
    private Long id;
    private Long userId;
    private String userName;
    private String userSkinTone;
    private String userUndertone;
    private String userLipPigmentation;
    private String userLipType;
    private Long brandId;
    private String brandName;
    private Long productId;
    private String productName;
    private Long shadeId;
    private String shadeName;
    private String pros;
    private String cons;
    private String additionalThoughts;
    private String bestSuitedFor;
    private LocalDateTime createdAt;

    private List<AnswerResponseDto> answers;
    private List<ImageResponseDto> images;

    @Getter
    @Setter
    @Builder
    public static class AnswerResponseDto {
        private String questionText;
        private String answerValue;
    }

    @Getter
    @Setter
    @Builder
    public static class ImageResponseDto {
        private String imageUrl;
        private String imageType;
    }
}
