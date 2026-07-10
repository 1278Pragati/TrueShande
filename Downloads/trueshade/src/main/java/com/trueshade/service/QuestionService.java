package com.trueshade.service;

import com.trueshade.dto.request.QuestionRequestDto;
import com.trueshade.dto.response.QuestionResponseDto;
import com.trueshade.entity.Question;
import com.trueshade.exception.ResourceNotFoundException;
import com.trueshade.mapper.QuestionMapper;
import com.trueshade.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class QuestionService {
    private final QuestionRepository questionRepository;

    public QuestionResponseDto createQuestion(QuestionRequestDto dto) {
        Question question = QuestionMapper.mapToEntity(dto);
        return QuestionMapper.mapToDto(questionRepository.save(question));
    }

    public List<QuestionResponseDto> getAllQuestions() {
        return questionRepository.findAll().stream()
                .map(QuestionMapper::mapToDto)
                .collect(Collectors.toList());
    }

    public QuestionResponseDto getQuestionById(Long id) {
        return QuestionMapper.mapToDto(getQuestionEntity(id));
    }

    public QuestionResponseDto updateQuestion(Long id, QuestionRequestDto dto) {
        Question question = getQuestionEntity(id);
        question.setQuestionText(dto.getQuestionText());
        question.setQuestionType(dto.getQuestionType());
        return QuestionMapper.mapToDto(questionRepository.save(question));
    }

    public void deleteQuestion(Long id) {
        Question question = getQuestionEntity(id);
        questionRepository.delete(question);
    }

    private Question getQuestionEntity(Long id) {
        return questionRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Question not found with id: " + id));
    }
}
