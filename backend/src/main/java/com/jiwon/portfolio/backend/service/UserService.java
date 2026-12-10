package com.jiwon.portfolio.backend.service;

import com.jiwon.portfolio.backend.dto.SignupRequest;
import com.jiwon.portfolio.backend.entity.User;
import com.jiwon.portfolio.backend.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository repository;

    private final PasswordEncoder passwordEncoder;

    public User signup(SignupRequest request) {

        if (repository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("이미 존재하는 아이디입니다.");
        }

        User user = new User();
        user.setUsername(request.getUsername());
        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        return repository.save(user);
    }

    public User login(
            String username,
            String password) {

        User user = repository
                .findByUsername(username)
                .orElse(null);

        // 아이디가 없거나 비밀번호가 틀리면 같은 401 응답 (어느 쪽이 틀렸는지 노출하지 않음)
        if (user == null
                || !passwordEncoder.matches(password, user.getPassword())) {
            throw new ResponseStatusException(
                    HttpStatus.UNAUTHORIZED,
                    "아이디 또는 비밀번호가 올바르지 않습니다."
            );
        }

        return user;
    }
}
