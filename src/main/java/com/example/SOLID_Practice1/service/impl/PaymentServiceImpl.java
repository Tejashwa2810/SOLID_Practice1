package com.example.SOLID_Practice1.service.impl;

import com.example.SOLID_Practice1.dto.PaymentRequest;
import com.example.SOLID_Practice1.dto.PaymentResponse;
import com.example.SOLID_Practice1.service.PaymentProcessor;
import com.example.SOLID_Practice1.service.PaymentService;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PaymentServiceImpl implements PaymentService {

    private final List<PaymentProcessor> processors;

    public PaymentServiceImpl(List<PaymentProcessor> processors){
        this.processors = processors;
    }

    @Override
    public PaymentResponse pay(PaymentRequest paymentRequest){
        return processors.stream()
                .filter(p -> p.supports(paymentRequest.getMethod()))
                .findFirst()
                .map(p->p.process(paymentRequest))
                .orElse(new PaymentResponse(true, "Unsupported payment method"));
    }
}
