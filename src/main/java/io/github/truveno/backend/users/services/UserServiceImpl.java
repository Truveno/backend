package io.github.truveno.backend.users.services;

import java.util.UUID;

import org.springframework.context.ApplicationEventPublisher;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import io.github.truveno.backend.users.UserCreatedEvent;
import io.github.truveno.backend.users.dtos.CreateUserDTO;
import io.github.truveno.backend.users.dtos.UserDTO;
import io.github.truveno.backend.users.models.User;
import io.github.truveno.backend.users.repositories.UserRepository;

@Service
public class UserServiceImpl implements UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final ApplicationEventPublisher events;

    public UserServiceImpl(UserRepository userRepository, PasswordEncoder passwordEncoder, ApplicationEventPublisher events) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.events = events;
    }

    @Override
    @Transactional(readOnly = true)
    public UserDTO findById(UUID id) {
        User user = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
        return mapToUserDTO(user);
    }

    @Override
    @Transactional
    public UserDTO createUser(CreateUserDTO data) {
        if (userRepository.existsByEmail(data.email().trim().toLowerCase())) {
            throw new DataIntegrityViolationException("Email already exists");
        }

        TruvenoNumberGenerator numberGenerator = new TruvenoNumberGenerator();
        
        User user = new User();
        user.setName(data.name());
        user.setEmail(data.email().trim().toLowerCase());
        user.setTruvenoNumber(numberGenerator.generate());
        user.setPassword(passwordEncoder.encode(data.password()));
        user.setEmailVerified(false);
        userRepository.save(user);
        
        events.publishEvent(new UserCreatedEvent(user.getId()));

        return mapToUserDTO(user);
    }

    private UserDTO mapToUserDTO(User user) {
        return new UserDTO(
            user.getName(),
            user.getEmail(),
            user.getTruvenoNumber(),
            user.getAccountStatus(),
            user.isEmailVerified()
        );
    }
    
}
