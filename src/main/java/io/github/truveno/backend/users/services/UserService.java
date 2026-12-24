package io.github.truveno.backend.users.services;

import java.util.UUID;

import io.github.truveno.backend.users.dtos.CreateUserDTO;
import io.github.truveno.backend.users.dtos.UserDTO;

public interface UserService {
    public UserDTO findById(UUID id);
    public UserDTO createUser(CreateUserDTO data);
}
