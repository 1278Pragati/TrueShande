package com.trueshade.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class ReviewRequestDto {

    @NotNull(message = "User ID is required")
    private Long userId;

    @NotNull(message = "Shade ID is required")
    private Long shadeId;

    private String pros;

    private String cons;

    private String additionalThoughts;

    private String bestSuitedFor;

    // Nested Answers payload
    private List<@Valid AnswerRequestDto> answers;

    // Nested Images payload
    private List<@Valid ReviewImageRequestDto> images;

    // --- Nested Static Classes for clean organization ---

    @Getter
    @Setter
    public static class AnswerRequestDto {
        @NotNull(message = "Question ID is required")
        private Long questionId;

        @NotBlank(message = "Answer value is required")
        private String answerValue;
    }

    @Getter
    @Setter
    public static class ReviewImageRequestDto {
        @NotBlank(message = "Image URL is required")
        private String imageUrl;

        @NotBlank(message = "Image type (SWATCH/LIP) is required")
        private String imageType;
    }
}
