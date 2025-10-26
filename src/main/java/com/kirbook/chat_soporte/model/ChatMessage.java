package com.kirbook.chat_soporte.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ChatMessage {
    private String remitente; // quién envía el mensaje
    private String destinatario; // a quién va dirigido (solo usado por el agente)
    private String contenido;
}