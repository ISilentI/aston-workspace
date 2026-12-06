package org.example._5jms.service;

import org.example._5jms.dto.request.UserRequestDto;
import org.example._5jms.dto.response.UserResponseDto;
import org.example._5jms.entity.User;
import org.example._5jms.event.UserEventPublisher;
import org.example._5jms.exception.ResourceNotFoundException;
import org.example._5jms.map.UserMapper;
import org.example._5jms.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final UserMapper userMapper;
    private final UserEventPublisher eventPublisher;

    public UserService(UserRepository userRepository, UserMapper userMapper, UserEventPublisher eventPublisher) {
        this.userRepository = userRepository;
        this.userMapper = userMapper;
        this.eventPublisher = eventPublisher;
    }

    @Transactional
    public UserResponseDto createUser(UserRequestDto request) {
        User user = userMapper.toEntity(request);
        User saved = userRepository.save(user);

        eventPublisher.publishUserCreated(saved.getEmail());

        return userMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<UserResponseDto> getAllUsers() {
        return userRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserResponseDto getUserById(Long id) {
        return userRepository.findById(id)
                .map(this::mapToResponse)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь с ID " + id + " не найден."));
    }

    @Transactional
    public UserResponseDto updateUser(Long id, UserRequestDto request) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь с ID " + id + " не найден."));

        user.setName(request.name());
        user.setEmail(request.email());
        user.setAge(request.age());
        return mapToResponse(userRepository.save(user));
    }

    @Transactional
    public void deleteUser(Long id) {
        User user = userRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Пользователь с ID " + id + " не найден."));

        userRepository.delete(user);

        eventPublisher.publishUserDeleted(user.getEmail());
    }

    private UserResponseDto mapToResponse(User user) {
        return new UserResponseDto(
                user.getId(),
                user.getName(),
                user.getEmail(),
                user.getAge(),
                user.getCreatedAt()
        );
    }
}