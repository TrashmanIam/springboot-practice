package org.trashman.bookstore.dto;

import jakarta.validation.constraints.NotBlank;
import org.trashman.bookstore.entity.Role;

public record RegisterRequest(
        @NotBlank String username,
        @NotBlank String password,
        Role role
) {}
