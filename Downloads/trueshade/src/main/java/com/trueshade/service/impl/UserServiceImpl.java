package com.trueshade.service.impl;

import com.trueshade.dto.request.UserRequestDto;
import com.trueshade.dto.response.UserResponseDto;
import com.trueshade.entity.User;
import com.trueshade.exception.ResourceNotFoundException;
import com.trueshade.mapper.UserMapper;
import com.trueshade.repository.UserRepository;
import com.trueshade.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;

    @Override
    public UserResponseDto createUser(UserRequestDto userDto) {
        if (userRepository.existsByEmail(userDto.getEmail())) {
            throw new RuntimeException("User already exists with email: " + userDto.getEmail());
        }

        User user = userMapper.toEntity(userDto);
        return userMapper.toDto(userRepository.save(user));
    }

    @Override
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(userMapper::toDto)
                .collect(Collectors.toList());
    }

    @Override
    public UserResponseDto getUserById(Long id) {
        return userMapper.toDto(getUserEntity(id));
    }

    @Override
    public UserResponseDto getUserByEmail(String email) {
        User user = userRepository.findByEmail(email)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with email: " + email));
        return userMapper.toDto(user);
    }

    @Override
    public UserResponseDto resolveUser(UserRequestDto userDto) {
        return userRepository.findByEmail(userDto.getEmail())
                .map(userMapper::toDto)
                .orElseGet(() -> userMapper.toDto(userRepository.save(userMapper.toEntity(userDto))));
    }

    private User getUserEntity(Long id) {
        return userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("User not found with id: " + id));
    }
}
