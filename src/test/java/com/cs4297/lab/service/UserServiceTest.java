package com.cs4297.lab.service;

import com.cs4297.lab.service.UserService;
import com.cs4297.lab.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class UserServiceTest {

    @Mock
    private UserRepository userRepo;

    @InjectMocks
    private UserService userService;

    @Test
    void testCreateUser_valid() {
        when(userRepo.existsByEmail("alice@example.com")).thenReturn(false);

        String result = userService.createUser("Alice", "alice@example.com");

        assertEquals("User Alice with email alice@example.com created.", result);
        verify(userRepo).save("Alice", "alice@example.com"); // verify save() was called
    }

    @Test
    void testCreateUser_duplicateEmail() {
        when(userRepo.existsByEmail("bob@example.com")).thenReturn(true);

        assertThrows(IllegalArgumentException.class, () ->
                userService.createUser("Bob", "bob@example.com")
        );
        verify(userRepo, never()).save(any(), any());
    }

    @Test
    void testValidateEmail() {
        assertTrue(userService.validateEmail("great@email.com"));
        assertFalse(userService.validateEmail("badmail.com"));
    }
}