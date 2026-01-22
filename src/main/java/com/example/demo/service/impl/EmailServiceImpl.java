package com.example.demo.service.impl;

import com.example.demo.dto.EmailRequest;
import com.example.demo.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;

@Service
public class EmailServiceImpl implements EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.from}")
    private String fromEmail;

    @Override
    public String sendSimpleEmail(EmailRequest request) {
        try {
            SimpleMailMessage message = new SimpleMailMessage();
            message.setFrom(fromEmail);
            message.setTo(request.getTo());
            message.setSubject(request.getSubject());
            message.setText(request.getMessage());

            mailSender.send(message);

            System.out.println("✅ Correo enviado a: " + request.getTo());
            return "✅ Correo enviado exitosamente a: " + request.getTo();

        } catch (Exception e) {
            System.err.println("❌ Error al enviar correo: " + e.getMessage());
            return "❌ Error: " + e.getMessage();
        }
    }

    @Override
    public String sendHtmlEmail(String to, String subject, String htmlContent) {
        try {
            MimeMessage mimeMessage = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(mimeMessage, true, "UTF-8");

            helper.setFrom(fromEmail);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(htmlContent, true); // true = HTML

            mailSender.send(mimeMessage);

            System.out.println("✅ Correo HTML enviado a: " + to);
            return "✅ Correo HTML enviado exitosamente a: " + to;

        } catch (MessagingException e) {
            System.err.println("❌ Error al enviar correo HTML: " + e.getMessage());
            return "❌ Error HTML: " + e.getMessage();
        }
    }
}