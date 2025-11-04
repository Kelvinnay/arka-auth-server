package com.arka.authserver.controller;

import com.arka.authserver.entity.User;
import com.arka.authserver.entity.dto.UserDto;
import com.arka.authserver.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

/**
 * REST controller for handling User-related API requests.
 * All endpoints are reactive and return a Mono.
 */
@RestController
@RequestMapping("/api/v1/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    /**
     * Endpoint to retrieve a user by their username.
     *
     * @param username The username of the user to find, passed as a path variable.
     * @return A Mono with a ResponseEntity containing the found User or a 404 Not Found status.
     */
    @GetMapping("/username/{username}")
    public Mono<ResponseEntity<User>> getUserByUsername(@PathVariable String username) {
        System.out.println("username -> "+username);
        return userService.getUserByUsername(username)
                .map(ResponseEntity::ok)
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
    @GetMapping("/id/{id}")
    public Mono<ResponseEntity<UserDto>> getUserByUsername(@PathVariable Long id) {
        System.out.println("username -> "+id);
        return userService.getUserById(id)
//                .map(ResponseEntity::ok)
                .map(user -> ResponseEntity.ok(UserDto.toDto(user)))
                .defaultIfEmpty(ResponseEntity.notFound().build());
    }
}