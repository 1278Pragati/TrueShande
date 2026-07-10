package com.trueshade.mapper;

import com.trueshade.dto.request.QuestionRequestDto;
import com.trueshade.dto.response.QuestionResponseDto;
import com.trueshade.entity.Question;

public class QuestionMapper {

    public static Question mapToEntity(QuestionRequestDto dto) {
        return Question.builder()
                .questionText(dto.getQuestionText())
                .questionType(dto.getQuestionType())
                .build();
    }

    public static QuestionResponseDto mapToDto(Question question) {
        return QuestionResponseDto.builder()
                .id(question.getId())
                .questionText(question.getQuestionText())
                .questionType(question.getQuestionType())
                .createdAt(question.getCreatedAt())
                .build();
    }
}
