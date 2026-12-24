package io.github.truveno.backend.users.dtos;

import io.github.truveno.backend.users.enums.AccountStatus;

public record UserDTO(
    String name,
    String email,
    String truvenoNumber,
    AccountStatus accountStatus,
    boolean isEmailVerified
) {
    
}
