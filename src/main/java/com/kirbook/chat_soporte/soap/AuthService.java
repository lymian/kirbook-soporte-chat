package com.kirbook.chat_soporte.soap;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.kirbook.auth.ValidateTokenResponse;

@Service
public class AuthService {

    @Autowired
    private AuthClient authClient;

    public ValidateTokenResponse validarToken(String token) {
        return authClient.validateToken(token);
    }
}