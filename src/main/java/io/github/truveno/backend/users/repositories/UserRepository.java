package io.github.truveno.backend.users.repositories;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.truveno.backend.users.models.User;

public interface UserRepository extends JpaRepository<User, UUID> {
    Optional<User> findByEmail(String email);
    Optional<User> findByTruvenoNumber(String truvenoNumber);
    boolean existsByEmail(String email);
}
