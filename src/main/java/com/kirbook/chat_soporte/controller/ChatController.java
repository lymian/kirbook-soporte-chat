package com.kirbook.chat_soporte.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.messaging.handler.annotation.MessageMapping;
import org.springframework.messaging.handler.annotation.Payload;
import org.springframework.messaging.simp.SimpMessageHeaderAccessor;
import org.springframework.messaging.simp.SimpMessagingTemplate;
import org.springframework.stereotype.Controller;
import com.kirbook.chat_soporte.model.ChatMessage;

@Controller
public class ChatController {

    @Autowired
    private SimpMessagingTemplate messagingTemplate;

    private final String agenteUsername = "soporte"; // opcional

    @MessageMapping("/cliente")
    public void clienteEnvíaMensaje(@Payload ChatMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String username = (String) headerAccessor.getSessionAttributes().get("username");
        String rol = (String) headerAccessor.getSessionAttributes().get("rol");

        // Forzar el remitente a venir del token, no del cliente HTML
        message.setRemitente(username);

        System.out.println("Cliente " + username + " envía mensaje al agente");
        // Enviar al agente
        messagingTemplate.convertAndSend("/topic/soporte", message);
    }

    @MessageMapping("/agente")
    public void agenteEnvíaMensaje(@Payload ChatMessage message, SimpMessageHeaderAccessor headerAccessor) {
        String username = (String) headerAccessor.getSessionAttributes().get("username");
        String rol = (String) headerAccessor.getSessionAttributes().get("rol");

        message.setRemitente(username);

        if ("ROLE_ADMIN".equals(rol) || "soporte".equalsIgnoreCase(username)) {
            messagingTemplate.convertAndSendToUser(
                    message.getDestinatario(),
                    "/queue/messages",
                    message);
            System.out.println("Agente " + username + " envía mensaje a " + message.getDestinatario());
        } else {
            System.out.println("Usuario " + username + " no autorizado para enviar como agente");
        }
    }

}
