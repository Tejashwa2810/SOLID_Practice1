package com.example.SOLID_Practice1.service.impl;

import com.example.SOLID_Practice1.dto.PaymentRequest;
import com.example.SOLID_Practice1.dto.PaymentResponse;
import com.example.SOLID_Practice1.service.PaymentProcessor;
import org.springframework.stereotype.Component;

@Component
public class CreditCardProcessor implements PaymentProcessor {

    @Override
    public boolean supports(String method){
        return method.equalsIgnoreCase("creditcard");
    }

    @Override
    public PaymentResponse process(PaymentRequest paymentRequest){
        return new PaymentResponse(true, "Credit card payment successful");
    }
}
