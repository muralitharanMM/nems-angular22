package com.nems.controller;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.nems.dto.user.UserCreateRequest;
import com.nems.dto.user.UserPasswordResetRequest;
import com.nems.dto.user.UserUpdateRequest;
import com.nems.dto.user.UserResponse;
import com.nems.dto.user.UserStatusRequest;
import com.nems.service.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/users")
@Validated
public class UserController {

    private static final Logger log =
            LoggerFactory.getLogger(UserController.class);

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<List<UserResponse>> getAllUsers() {

        log.info("Fetching all users");

        return ResponseEntity.ok(userService.getAllUsers());
    }
    

@PatchMapping("/{id}/status")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<Void> updateUserStatus(
        @PathVariable Long id,
        @Valid @RequestBody UserStatusRequest request) {

    userService.updateUserStatus(id, request);

    return ResponseEntity.noContent().build();
}

@PatchMapping("/{id}/password")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<Void> resetPassword(
        @PathVariable Long id,
        @Valid @RequestBody UserPasswordResetRequest request) {

    userService.resetPassword(id, request);

    return ResponseEntity.noContent().build();
}

@DeleteMapping("/{id}")
@PreAuthorize("hasRole('ADMIN')")
public ResponseEntity<Void> deleteUser(@PathVariable Long id) {

    userService.deleteUser(id);

    return ResponseEntity.noContent().build();
}

    @GetMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> getUserById(
            @PathVariable Long id) {

        return ResponseEntity.ok(userService.getUserById(id));
    }

    @PostMapping
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> createUser(
            @Valid @RequestBody UserCreateRequest request) {

        log.info("Creating user: {}", request.getUsername());

        UserResponse response = userService.createUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @PutMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    public ResponseEntity<UserResponse> updateUser(
            @PathVariable Long id,
            @Valid @RequestBody UserUpdateRequest request) {

        log.info("Updating user ID: {}", id);

        return ResponseEntity.ok(
                userService.updateUser(id, request));
    }
}
