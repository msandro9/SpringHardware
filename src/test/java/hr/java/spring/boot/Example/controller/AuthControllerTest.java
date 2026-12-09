package hr.java.spring.boot.Example.controller;

import hr.java.spring.boot.Example.domain.RefreshToken;
import hr.java.spring.boot.Example.domain.UserInfo;
import hr.java.spring.boot.Example.dto.AuthRequestDTO;
import hr.java.spring.boot.Example.dto.JwtResponseDTO;
import hr.java.spring.boot.Example.dto.RefreshTokenRequestDTO;
import hr.java.spring.boot.Example.service.JwtService;
import hr.java.spring.boot.Example.service.RefreshTokenService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;

import java.time.Instant;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthControllerTest {

    @Mock
    private AuthenticationManager authenticationManager;

    @Mock
    private JwtService jwtService;

    @Mock
    private RefreshTokenService refreshTokenService;

    @InjectMocks
    private AuthController authController;

    @Test
    void testAuthenticateAndGetToken_Success() {
        // Arrange
        AuthRequestDTO request = new AuthRequestDTO("user", "password");

        Authentication authentication = mock(Authentication.class);
        when(authentication.isAuthenticated()).thenReturn(true);
        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenReturn(authentication);

        RefreshToken refreshToken = RefreshToken.builder().token("refresh-token-123").build();
        when(refreshTokenService.createRefreshToken("user")).thenReturn(refreshToken);
        when(jwtService.generateToken("user")).thenReturn("access-token-123");

        // Act
        JwtResponseDTO response = authController.authenticateAndGetToken(request);

        // Assert
        assertNotNull(response);
        assertEquals("access-token-123", response.getAccessToken());
        assertEquals("refresh-token-123", response.getToken());

        verify(authenticationManager, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(refreshTokenService, times(1)).createRefreshToken("user");
        verify(jwtService, times(1)).generateToken("user");
    }

    @Test
    void testAuthenticateAndGetToken() {
        // Arrange
        AuthRequestDTO request = new AuthRequestDTO("wrongUser", "wrongPassword");

        when(authenticationManager.authenticate(any(UsernamePasswordAuthenticationToken.class)))
                .thenThrow(new BadCredentialsException("Bad credentials"));

        // Act + Assert
        BadCredentialsException exception = assertThrows(BadCredentialsException.class,
                () -> authController.authenticateAndGetToken(request));

        assertEquals("Bad credentials", exception.getMessage());

        verify(authenticationManager, times(1)).authenticate(any(UsernamePasswordAuthenticationToken.class));
        verify(refreshTokenService, never()).createRefreshToken(anyString());
        verify(jwtService, never()).generateToken(anyString());
    }

    @Test
    void testRefreshToken_Success() {
        // Arrange
        UserInfo userInfo = new UserInfo();
        userInfo.setUsername("user");

        RefreshToken refreshToken = RefreshToken.builder()
                .token("refresh-token-123")
                .expiryDate(Instant.now().plusSeconds(3600))
                .userInfo(userInfo)
                .build();

        RefreshTokenRequestDTO request = new RefreshTokenRequestDTO("refresh-token-123");

        when(refreshTokenService.findByToken("refresh-token-123")).thenReturn(Optional.of(refreshToken));
        when(refreshTokenService.verifyExpiration(refreshToken)).thenReturn(refreshToken);
        when(jwtService.generateToken("user")).thenReturn("new-access-token");

        // Act
        JwtResponseDTO response = authController.refreshToken(request);

        // Assert
        assertNotNull(response);
        assertEquals("new-access-token", response.getAccessToken());
        assertEquals("refresh-token-123", response.getToken());

        verify(refreshTokenService, times(1)).findByToken("refresh-token-123");
        verify(refreshTokenService, times(1)).verifyExpiration(refreshToken);
        verify(jwtService, times(1)).generateToken("user");
    }

    @Test
    void testRefreshToken_Failure() {
        // Arrange
        RefreshTokenRequestDTO request = new RefreshTokenRequestDTO("invalid-token");

        when(refreshTokenService.findByToken("invalid-token")).thenReturn(Optional.empty());

        // Act + Assert
        RuntimeException exception = assertThrows(RuntimeException.class,
                () -> authController.refreshToken(request));

        assertEquals("Refresh token is not in DB!", exception.getMessage());

        verify(refreshTokenService, times(1)).findByToken("invalid-token");
        verify(refreshTokenService, never()).verifyExpiration(any(RefreshToken.class));
        verify(jwtService, never()).generateToken(anyString());
    }
}