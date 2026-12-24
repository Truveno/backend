package io.github.truveno.backend.users.dtos;

public record CreateUserDTO(
    String name,
    String email,
    String password
) {
    
}
