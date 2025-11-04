package com.arka.authserver.service;
import com.arka.authserver.entity.User;
import com.arka.authserver.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * Service layer for managing User-related business logic.
 * It uses the UserRepository to perform data access operations.
 */
@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    public Mono<User> getUserByUsername(String username) {
        System.out.println("getUserByUsername(String username) - > "+ username);
        return userRepository.findByUsername(username);
    }
    public Mono<User> getUserById(long id) {
        System.out.println("getUserByUsername(String username) - > "+ id);
        return userRepository.findById(id);
    }
}