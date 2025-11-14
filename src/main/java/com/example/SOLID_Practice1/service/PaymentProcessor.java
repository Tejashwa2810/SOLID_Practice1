package com.example.SOLID_Practice1.service;

import com.example.SOLID_Practice1.dto.PaymentRequest;
import com.example.SOLID_Practice1.dto.PaymentResponse;

public interface PaymentProcessor {
    boolean supports(String method);
    PaymentResponse process(PaymentRequest request);
}
