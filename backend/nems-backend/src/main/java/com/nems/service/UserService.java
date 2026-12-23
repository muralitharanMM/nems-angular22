package com.nems.service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.nems.dto.user.UserCreateRequest;
import com.nems.dto.user.UserPasswordResetRequest;
import com.nems.dto.user.UserUpdateRequest;
import com.nems.dto.user.UserResponse;
import com.nems.dto.user.UserStatusRequest;
import com.nems.entity.AppUser;
import com.nems.entity.Role;
import com.nems.entity.enums.RoleName;
import com.nems.repository.AppUserRepository;
import com.nems.repository.RoleRepository;

@Service
@Transactional
public class UserService {

    private final AppUserRepository appUserRepository;
    private final RoleRepository roleRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(
            AppUserRepository appUserRepository,
            RoleRepository roleRepository,
            PasswordEncoder passwordEncoder) {

        this.appUserRepository = appUserRepository;
        this.roleRepository = roleRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public UserResponse createUser(UserCreateRequest request) {

        if (appUserRepository.existsByUsername(request.getUsername())) {
            throw new IllegalArgumentException("Username already exists");
        }

        AppUser user = new AppUser();

        user.setUsername(request.getUsername());
        user.setPasswordHash(
                passwordEncoder.encode(request.getPassword()));
        user.setEnabled(true);

        user.setRoles(getRoles(request.getRoles()));

        AppUser savedUser = appUserRepository.save(user);

        return mapToResponse(savedUser);
    }

    @Transactional(readOnly = true)
    public List<UserResponse> getAllUsers() {

        return appUserRepository.findAllWithRoles()
                .stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Transactional(readOnly = true)
    public UserResponse getUserById(Long id) {

        AppUser user = appUserRepository.findWithRolesById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + id));

        return mapToResponse(user);
    }

    public UserResponse updateUser(Long id, UserUpdateRequest request) {

        AppUser user = appUserRepository.findWithRolesById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + id));

        appUserRepository.findByUsername(request.getUsername())
                .filter(existing -> !existing.getId().equals(id))
                .ifPresent(existing -> {
                    throw new IllegalArgumentException(
                            "Username already exists");
                });

        user.setUsername(request.getUsername());
        user.setRoles(getRoles(request.getRoles()));

        AppUser updatedUser = appUserRepository.save(user);

        return mapToResponse(updatedUser);
    }

    private Set<Role> getRoles(Set<RoleName> roleNames) {

        return roleNames.stream()
                .map(roleName -> roleRepository.findByRoleName(roleName)
                        .orElseThrow(() ->
                                new IllegalArgumentException(
                                        "Role not found: " + roleName)))
                .collect(Collectors.toSet());
    }

    private UserResponse mapToResponse(AppUser user) {

        UserResponse response = new UserResponse();

        response.setId(user.getId());
        response.setUsername(user.getUsername());
        response.setEnabled(user.isEnabled());
        response.setCreatedAt(user.getCreatedAt());

        response.setRoles(
                user.getRoles().stream()
                        .map(Role::getRoleName)
                        .collect(Collectors.toSet()));

        return response;
    }
    
    public void updateUserStatus(Long id, UserStatusRequest request) {

        AppUser user = appUserRepository.findWithRolesById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + id));

        boolean disabling = !request.getEnabled();

        if (disabling && user.isEnabled() && isAdmin(user)) {
            ensureAnotherEnabledAdminExists();
        }

        user.setEnabled(request.getEnabled());
        appUserRepository.save(user);
    }

    public void resetPassword(
            Long id, UserPasswordResetRequest request) {

        AppUser user = appUserRepository.findById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + id));

        user.setPasswordHash(
                passwordEncoder.encode(request.getNewPassword()));

        appUserRepository.save(user);
    }

    public void deleteUser(Long id) {

        AppUser user = appUserRepository.findWithRolesById(id)
                .orElseThrow(() ->
                        new IllegalArgumentException("User not found: " + id));

        if (user.isEnabled() && isAdmin(user)) {
            ensureAnotherEnabledAdminExists();
        }

        appUserRepository.delete(user);
    }

    private boolean isAdmin(AppUser user) {

        return user.getRoles().stream()
                .anyMatch(role -> role.getRoleName() == RoleName.ADMIN);
    }

    private void ensureAnotherEnabledAdminExists() {

        long adminCount = appUserRepository
                .countEnabledUsersWithRole(RoleName.ADMIN);

        if (adminCount <= 1) {
            throw new IllegalStateException(
                    "Operation not allowed. At least one enabled ADMIN must exist.");
        }
    }
}
