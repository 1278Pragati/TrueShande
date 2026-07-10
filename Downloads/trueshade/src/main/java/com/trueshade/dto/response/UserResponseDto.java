package com.trueshade.dto.response;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class UserResponseDto {
    private Long id;
    private String name;
    private String email;
    private String skinTone;
    private String undertone;
    private String lipPigmentation;
    private String lipType;
    private LocalDateTime createdAt;
}
