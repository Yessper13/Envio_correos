package com.example.demo.service;

import com.example.demo.dto.EmailRequest;

public interface EmailService {
    String sendSimpleEmail(EmailRequest request);
    String sendHtmlEmail(String to, String subject, String htmlContent);
}