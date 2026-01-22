package com.example.demo.controller;

import com.example.demo.dto.EmailHtmlRequest;
import com.example.demo.dto.EmailRequest;
import com.example.demo.service.EmailService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/email")
@CrossOrigin(origins = "*")
public class EmailController {

    @Autowired
    private EmailService emailService;

    // ==================== CORREOS SIMPLES ====================

    @PostMapping("/send")
    public ResponseEntity<?> sendEmail(@Valid @RequestBody EmailRequest request,
                                       BindingResult bindingResult) {
        if (bindingResult.hasErrors()) {
            return ResponseEntity.badRequest().body("❌ Error: " +
                    bindingResult.getFieldError().getDefaultMessage());
        }

        String result = emailService.sendSimpleEmail(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/test")
    public ResponseEntity<String> testEmail(@RequestParam String email) {
        if (!isValidEmail(email)) {
            return ResponseEntity.badRequest().body("❌ Email inválido");
        }

        EmailRequest request = new EmailRequest();
        request.setTo(email);
        request.setSubject("✅ ¡Prueba exitosa desde Spring Boot!");
        request.setMessage(
                "¡Hola!\n\n" +
                        "Este es un correo de prueba enviado desde nuestra aplicación Spring Boot.\n\n" +
                        "Detalles técnicos:\n" +
                        "- Servidor: smtp.gmail.com\n" +
                        "- Puerto: 587\n" +
                        "- TLS: Habilitado\n" +
                        "- Fecha: " + new java.util.Date() + "\n\n" +
                        "¡Gracias por probar nuestro servicio!"
        );

        String result = emailService.sendSimpleEmail(request);
        return ResponseEntity.ok(result);
    }

    @GetMapping("/welcome")
    public ResponseEntity<String> welcomeEmail(@RequestParam String email,
                                               @RequestParam String name) {
        if (!isValidEmail(email)) {
            return ResponseEntity.badRequest().body("❌ Email inválido");
        }

        EmailRequest request = new EmailRequest();
        request.setTo(email);
        request.setSubject("🎉 ¡Bienvenido " + name + " a nuestra plataforma!");
        request.setMessage(
                "Hola " + name + ",\n\n" +
                        "Te damos la más cordial bienvenida a nuestro servicio.\n\n" +
                        "Estamos emocionados de tenerte con nosotros y esperamos que disfrutes " +
                        "de todas las funcionalidades que ofrecemos.\n\n" +
                        "Si tienes alguna pregunta, no dudes en contactarnos.\n\n" +
                        "¡Saludos cordiales!\n" +
                        "El equipo de soporte"
        );

        String result = emailService.sendSimpleEmail(request);
        return ResponseEntity.ok(result);
    }

    // ==================== CORREOS HTML ====================

    @PostMapping("/send-html")
    public ResponseEntity<?> sendHtmlEmail(@RequestBody EmailHtmlRequest request) {
        try {
            if (request.getTo() == null || request.getTo().isEmpty()) {
                return ResponseEntity.badRequest().body("❌ Email destinatario es requerido");
            }

            String result = emailService.sendHtmlEmail(request.getTo(),
                    request.getSubject(),
                    request.getHtmlContent());
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("❌ Error: " + e.getMessage());
        }
    }

    @GetMapping("/welcome-html")
    public ResponseEntity<String> sendWelcomeHtml(@RequestParam String email,
                                                  @RequestParam String name) {
        if (!isValidEmail(email)) {
            return ResponseEntity.badRequest().body("❌ Email inválido");
        }

        String htmlContent = "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; }" +
                "        .container { max-width: 600px; margin: 0 auto; padding: 20px; }" +
                "        .header { background: linear-gradient(45deg, #4CAF50, #45a049); color: white; padding: 30px; text-align: center; border-radius: 10px 10px 0 0; }" +
                "        .content { padding: 30px; background-color: #f9f9f9; }" +
                "        .button { background-color: #4CAF50; color: white; padding: 12px 24px; text-decoration: none; border-radius: 5px; display: inline-block; }" +
                "        .footer { text-align: center; padding: 20px; color: #777; font-size: 12px; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='container'>" +
                "        <div class='header'>" +
                "            <h1>¡Bienvenido, " + name + "!</h1>" +
                "        </div>" +
                "        <div class='content'>" +
                "            <p>Nos alegra mucho que te hayas unido a nuestra comunidad.</p>" +
                "            <p>Con tu cuenta, ahora puedes:</p>" +
                "            <ul>" +
                "                <li>Enviar correos electrónicos personalizados</li>" +
                "                <li>Usar plantillas HTML predefinidas</li>" +
                "                <li>Recibir notificaciones importantes</li>" +
                "                <li>Y mucho más...</li>" +
                "            </ul>" +
                "            <p>Para comenzar, visita nuestra plataforma:</p>" +
                "            <a href='http://localhost:8080' class='button'>Ir a la plataforma</a>" +
                "        </div>" +
                "        <div class='footer'>" +
                "            <p>© " + java.time.Year.now() + " Spring Boot Email Demo</p>" +
                "            <p>Este es un correo automático, por favor no responder.</p>" +
                "        </div>" +
                "    </div>" +
                "</body>" +
                "</html>";

        String result = emailService.sendHtmlEmail(email,
                "🎉 ¡Bienvenido " + name + "!",
                htmlContent);
        return ResponseEntity.ok(result);
    }

    // ==================== ENDPOINTS DE DIAGNÓSTICO ====================

    @GetMapping("/health")
    public ResponseEntity<String> healthCheck() {
        return ResponseEntity.ok("✅ Servicio de correo funcionando correctamente");
    }

    @GetMapping("/status")
    public ResponseEntity<String> status() {
        return ResponseEntity.ok("✅ Servicio activo - " + new java.util.Date());
    }

    @GetMapping("/info")
    public ResponseEntity<String> info() {
        return ResponseEntity.ok(
                "📧 Spring Boot Email Service\n" +
                        "Versión: 1.0.0\n" +
                        "Estado: Operativo\n" +
                        "Fecha: " + new java.util.Date()
        );
    }

    // ==================== PÁGINA PRINCIPAL DE LA API ====================

    @GetMapping("/")
    public String apiHome() {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <meta charset='UTF-8'>" +
                "    <meta name='viewport' content='width=device-width, initial-scale=1.0'>" +
                "    <title>📧 API de Correos</title>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; max-width: 800px; margin: 0 auto; padding: 20px; }" +
                "        h1 { color: #4CAF50; }" +
                "        .endpoint { background: #f5f5f5; padding: 15px; margin: 10px 0; border-left: 4px solid #4CAF50; }" +
                "        .method { display: inline-block; padding: 5px 10px; border-radius: 4px; color: white; font-weight: bold; margin-right: 10px; }" +
                "        .get { background: #4CAF50; }" +
                "        .post { background: #2196F3; }" +
                "        .example { background: #e8f5e9; padding: 10px; border-radius: 4px; font-family: monospace; margin: 10px 0; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <h1>📧 API de Correos Spring Boot</h1>" +
                "    <p>Servicio REST para envío de correos electrónicos</p>" +

                "    <h2>Endpoints disponibles:</h2>" +

                "    <div class='endpoint'>" +
                "        <span class='method get'>GET</span> <strong>/api/email/test?email=destino@email.com</strong><br>" +
                "        <em>Envía un correo de prueba</em>" +
                "    </div>" +

                "    <div class='endpoint'>" +
                "        <span class='method post'>POST</span> <strong>/api/email/send</strong><br>" +
                "        <em>Envía un correo personalizado</em>" +
                "        <div class='example'>" +
                "            {\n" +
                "              \"to\": \"destino@email.com\",\n" +
                "              \"subject\": \"Asunto\",\n" +
                "              \"message\": \"Contenido del mensaje\"\n" +
                "            }" +
                "        </div>" +
                "    </div>" +

                "    <div class='endpoint'>" +
                "        <span class='method get'>GET</span> <strong>/api/email/welcome?email=X&name=Y</strong><br>" +
                "        <em>Envía un correo de bienvenida</em>" +
                "    </div>" +

                "    <div class='endpoint'>" +
                "        <span class='method get'>GET</span> <strong>/api/email/welcome-html?email=X&name=Y</strong><br>" +
                "        <em>Envía un correo HTML de bienvenida</em>" +
                "    </div>" +

                "    <div class='endpoint'>" +
                "        <span class='method get'>GET</span> <strong>/api/email/health</strong><br>" +
                "        <em>Verifica el estado del servicio</em>" +
                "    </div>" +

                "    <div class='endpoint'>" +
                "        <span class='method get'>GET</span> <strong>/api/email/status</strong><br>" +
                "        <em>Información de estado del servicio</em>" +
                "    </div>" +

                "    <p><strong>Nota:</strong> Reemplaza X e Y con los valores correspondientes.</p>" +
                "</body>" +
                "</html>";
    }

    // ==================== MÉTODOS AUXILIARES ====================

    private boolean isValidEmail(String email) {
        if (email == null || email.isEmpty()) {
            return false;
        }
        // Expresión regular simple para validar email
        String emailRegex = "^[A-Za-z0-9+_.-]+@(.+)$";
        return email.matches(emailRegex);
    }
}