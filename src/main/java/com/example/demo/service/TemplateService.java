package com.example.demo.service;

import org.springframework.stereotype.Service;

@Service
public class TemplateService {

    public String getWelcomeTemplate(String nombre, String empresa) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; line-height: 1.6; color: #333; }" +
                "        .container { max-width: 600px; margin: 0 auto; padding: 20px; border: 1px solid #ddd; border-radius: 10px; }" +
                "        .header { background-color: #4CAF50; color: white; padding: 20px; text-align: center; border-radius: 10px 10px 0 0; }" +
                "        .content { padding: 30px; }" +
                "        .button { display: inline-block; background-color: #4CAF50; color: white; padding: 12px 24px; text-decoration: none; border-radius: 5px; margin-top: 20px; }" +
                "        .footer { text-align: center; margin-top: 30px; font-size: 12px; color: #777; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='container'>" +
                "        <div class='header'>" +
                "            <h1>¡Bienvenido, " + nombre + "!</h1>" +
                "        </div>" +
                "        <div class='content'>" +
                "            <p>Nos alegra mucho que te hayas registrado en " + empresa + ".</p>" +
                "            <p>Ahora podrás disfrutar de todas nuestras funcionalidades.</p>" +
                "            <a href='http://localhost:8080' class='button'>Ir a la aplicación</a>" +
                "        </div>" +
                "        <div class='footer'>" +
                "            <p>© 2024 " + empresa + ". Todos los derechos reservados.</p>" +
                "            <p>Este es un correo automático, por favor no responder.</p>" +
                "        </div>" +
                "    </div>" +
                "</body>" +
                "</html>";
    }

    public String getNotificationTemplate(String titulo, String mensaje, String accionUrl) {
        return "<!DOCTYPE html>" +
                "<html>" +
                "<head>" +
                "    <style>" +
                "        body { font-family: Arial, sans-serif; }" +
                "        .card { border: 1px solid #ddd; border-radius: 8px; padding: 20px; }" +
                "        .btn { background-color: #007bff; color: white; padding: 10px 20px; text-decoration: none; border-radius: 5px; }" +
                "    </style>" +
                "</head>" +
                "<body>" +
                "    <div class='card'>" +
                "        <h2>" + titulo + "</h2>" +
                "        <p>" + mensaje + "</p>" +
                "        <a href='" + accionUrl + "' class='btn'>Tomar acción</a>" +
                "    </div>" +
                "</body>" +
                "</html>";
    }
}