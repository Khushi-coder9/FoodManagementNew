package com.foodwaste.service;

import com.foodwaste.entity.Role;
import com.foodwaste.entity.User;
import com.foodwaste.exception.ForbiddenException;
import com.foodwaste.exception.UnauthorizedException;
import com.foodwaste.repository.DonorRepository;
import com.foodwaste.repository.NGORepository;
import com.foodwaste.repository.UserRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpSession;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class AuthServiceTest {
    private UserRepository userRepository;
    private AuthService authService;

    @BeforeEach
    void setUp() {
        userRepository = mock(UserRepository.class);
        authService = new AuthService(userRepository, mock(DonorRepository.class), mock(NGORepository.class));
    }

    @Test
    void unauthenticatedSessionIsRejected() {
        assertThrows(UnauthorizedException.class, () -> authService.requireRole(new MockHttpSession(), Role.DONOR));
    }

    @Test
    void sessionCannotUseAnotherRole() {
        User ngo = new User();
        ngo.setId(7L);
        ngo.setRole(Role.NGO);
        when(userRepository.findById(7L)).thenReturn(Optional.of(ngo));
        MockHttpSession session = new MockHttpSession();
        session.setAttribute(AuthService.USER_ID, 7L);

        assertThrows(ForbiddenException.class, () -> authService.requireRole(session, Role.DONOR));
    }
}
