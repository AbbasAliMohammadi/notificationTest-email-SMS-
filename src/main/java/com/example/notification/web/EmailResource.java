package com.example.notification.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notification.service.EmailService;

import lombok.RequiredArgsConstructor;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/emails")
public class EmailResource {

    private final EmailService emailService;

    @GetMapping("/send-test")
    public void sendTestEmail() {
        emailService.sendEmail();
    }

}
