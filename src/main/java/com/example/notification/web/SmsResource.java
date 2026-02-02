package com.example.notification.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.notification.service.SmsService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/sms")
@RequiredArgsConstructor
public class SmsResource {

    private final SmsService smsService;

    @GetMapping
    public void sendTestSms() {
        smsService.sendSms();
    }

}
