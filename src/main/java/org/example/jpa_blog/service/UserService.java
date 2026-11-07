package org.example.jpa_blog.service;

import lombok.RequiredArgsConstructor;
import org.example.jpa_blog.domain.User;
import org.example.jpa_blog.dto.AddUserRequest;
import org.example.jpa_blog.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private  final UserRepository userRepository;
    private  final PasswordEncoder passwordEncoder;
    public Long save(AddUserRequest dto) {
       return userRepository.save(User.builder()
               .email(dto.getEmail())
               .password(passwordEncoder.encode(dto.getPassword()))
               .build()).getId();
    }
}
