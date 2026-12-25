package com.workintech.twitter_clone_api.service;

import com.workintech.twitter_clone_api.entity.Role;
import com.workintech.twitter_clone_api.entity.User;
import com.workintech.twitter_clone_api.repository.RoleRepository;
import com.workintech.twitter_clone_api.repository.UserRepository;
import com.workintech.twitter_clone_api.service.impl.AuthenticationServiceImpl;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class AuthenticationServiceTest {

    @Mock
    private UserRepository userRepository;
    @Mock
    private RoleRepository roleRepository;
    @Mock
    private PasswordEncoder passwordEncoder;
    @InjectMocks
    private AuthenticationServiceImpl authService;

    @Test
    void registerEncodesPasswordAndGivesUserRole() {
        Role role = new Role(1, "USER");
        when(userRepository.findUserByEmail("ada@example.com")).thenReturn(Optional.empty());
        when(roleRepository.findByAuthority("USER")).thenReturn(Optional.of(role));
        when(passwordEncoder.encode("pw")).thenReturn("hashed");
        when(userRepository.save(any(User.class))).thenAnswer(call -> call.getArgument(0));

        User user = authService.register("ada", "ada@example.com", "pw");

        assertEquals("hashed", user.getPassword());
        assertEquals(Set.of(role), user.getRoles());
    }

    @Test
    void registerRejectsExistingEmail() {
        when(userRepository.findUserByEmail("ada@example.com")).thenReturn(Optional.of(new User()));

        assertThrows(IllegalArgumentException.class,
                () -> authService.register("ada", "ada@example.com", "pw"));
        verify(userRepository, never()).save(any());
    }
}
