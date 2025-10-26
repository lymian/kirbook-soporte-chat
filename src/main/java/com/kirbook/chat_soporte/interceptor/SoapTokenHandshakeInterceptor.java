package com.kirbook.chat_soporte.interceptor;

import java.net.URI;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.server.ServerHttpRequest;
import org.springframework.http.server.ServerHttpResponse;
import org.springframework.stereotype.Component;
import org.springframework.web.socket.WebSocketHandler;
import org.springframework.web.socket.server.HandshakeInterceptor;

import com.kirbook.auth.ValidateTokenResponse;
import com.kirbook.chat_soporte.soap.AuthClient;

@Component
public class SoapTokenHandshakeInterceptor implements HandshakeInterceptor {

    @Autowired
    private AuthClient authClient;

    @Override
    public boolean beforeHandshake(ServerHttpRequest request,
            ServerHttpResponse response,
            WebSocketHandler wsHandler,
            Map<String, Object> attributes) throws Exception {

        URI uri = request.getURI();
        String query = uri.getQuery();

        if (query != null && query.contains("token=")) {
            String token = query.split("token=")[1];

            ValidateTokenResponse authResponse = authClient.validateToken(token);

            if (authResponse != null && authResponse.isValid()) {
                attributes.put("userId", authResponse.getId());
                attributes.put("username", authResponse.getUsername());
                attributes.put("rol", authResponse.getRol());
                attributes.put("simpUser", authResponse.getUsername()); // 👍
                System.out.println(
                        "Usuario conectado: " + authResponse.getUsername() + " con rol " + authResponse.getRol());
                return true;
            }

        }

        response.setStatusCode(HttpStatus.UNAUTHORIZED);
        return false; // conexión rechazada
    }

    @Override
    public void afterHandshake(ServerHttpRequest request,
            ServerHttpResponse response,
            WebSocketHandler wsHandler,
            Exception exception) {
    }
}