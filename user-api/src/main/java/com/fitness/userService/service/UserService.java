package com.fitness.userService.service;

import com.fitness.userService.dto.RegisterRequest;
import com.fitness.userService.dto.UserResponse;
import com.fitness.userService.mapper.UserMapper;
import com.fitness.userService.model.User;
import com.fitness.userService.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


@Service
public class UserService {

    @Autowired
    UserRepository userRepository;

    public UserResponse register(RegisterRequest request) {
        if (userRepository.existsByEmail(request.email())) {
            throw new RuntimeException("user already exists with that email");
        }
        User user = UserMapper.INSTANCE.toEntity(request);
        return UserMapper.INSTANCE.toDto(userRepository.save(user));
    }

    public UserResponse getUserProfile(String userId) {

        User user = userRepository.findById(userId).orElseThrow(() -> new RuntimeException("user doesnt exist"));
        return UserMapper.INSTANCE.toDto(user);
    }

    public Boolean existsByUserId(String userId) {
        return userRepository.existsById(userId);
    }
}
