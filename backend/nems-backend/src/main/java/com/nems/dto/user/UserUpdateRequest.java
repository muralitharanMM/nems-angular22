package com.nems.dto.user;


import java.util.Set;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

import com.nems.entity.enums.RoleName;

public class UserUpdateRequest {

    @NotBlank(message = "Username is required")
    @Size(min = 4, max = 100)
    private String username;

    @NotEmpty(message = "At least one role must be assigned")
    private Set<RoleName> roles;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public Set<RoleName> getRoles() {
        return roles;
    }

    public void setRoles(Set<RoleName> roles) {
        this.roles = roles;
    }
}
