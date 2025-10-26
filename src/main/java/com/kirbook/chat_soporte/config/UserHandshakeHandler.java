package com.kirbook.chat_soporte.config;

import java.security.Principal;
import java.util.Map;

import org.springframework.http.server.ServerHttpRequest;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.support.DefaultHandshakeHandler;

public class UserHandshakeHandler extends DefaultHandshakeHandler {

    @Override
    protected Principal determineUser(ServerHttpRequest request, WebSocketHandler wsHandler,
            Map<String, Object> attributes) {
        String username = (String) attributes.get("username");

        if (username == null || username.isEmpty()) {
            username = "anon-" + System.currentTimeMillis();
        }

        // 💡 Hacemos la variable final para poder usarla en la lambda
        final String userFinal = username;

        // Devuelve un objeto Principal que identifica al usuario
        return () -> userFinal;
    }
}
