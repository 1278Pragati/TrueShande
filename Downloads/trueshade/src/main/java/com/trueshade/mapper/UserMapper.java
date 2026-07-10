package com.trueshade.mapper;

import com.trueshade.dto.request.UserRequestDto;
import com.trueshade.dto.response.UserResponseDto;
import com.trueshade.entity.User;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public User toEntity(UserRequestDto dto) {
        User user = new User();
        user.setName(dto.getName());
        user.setEmail(dto.getEmail());
        user.setSkinTone(dto.getSkinTone());
        user.setUndertone(dto.getUndertone());
        user.setLipPigmentation(dto.getLipPigmentation());
        user.setLipType(dto.getLipType());
        return user;
    }

    public UserResponseDto toDto(User user) {
        return UserResponseDto.builder()
                .id(user.getId())
                .name(user.getName())
                .email(user.getEmail())
                .skinTone(user.getSkinTone())
                .undertone(user.getUndertone())
                .lipPigmentation(user.getLipPigmentation())
                .lipType(user.getLipType())
                .createdAt(user.getCreatedAt())
                .build();
    }
}
