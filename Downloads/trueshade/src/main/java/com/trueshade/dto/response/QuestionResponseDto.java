package com.trueshade.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class QuestionResponseDto {
    private Long id;
    private String questionText;
    private String questionType;
    private LocalDateTime createdAt;
}
