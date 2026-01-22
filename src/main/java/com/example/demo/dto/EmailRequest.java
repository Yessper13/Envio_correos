package com.example.demo.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class EmailRequest {

    @NotEmpty(message = "El destinatario es requerido")
    @Email(message = "El email no es válido")
    private String to;

    @Size(max = 100, message = "El asunto no puede tener más de 100 caracteres")
    private String subject;

    @NotEmpty(message = "El mensaje no puede estar vacío")
    @Size(max = 1000, message = "El mensaje no puede tener más de 1000 caracteres")
    private String message;

    // Getters y Setters
    public String getTo() { return to; }
    public void setTo(String to) { this.to = to; }

    public String getSubject() { return subject; }
    public void setSubject(String subject) { this.subject = subject; }

    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}