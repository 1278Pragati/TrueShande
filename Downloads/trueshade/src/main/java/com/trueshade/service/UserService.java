package com.trueshade.service;

import com.trueshade.dto.request.UserRequestDto;
import com.trueshade.dto.response.UserResponseDto;
import java.util.List;

public interface UserService {
    UserResponseDto createUser(UserRequestDto userDto);
    List<UserResponseDto> getAllUsers();
    UserResponseDto getUserById(Long id);
    UserResponseDto getUserByEmail(String email);
    UserResponseDto resolveUser(UserRequestDto userDto);
}
