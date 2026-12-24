package io.github.truveno.backend.users;

import java.util.UUID;

public record UserCreatedEvent(UUID userId) {
}