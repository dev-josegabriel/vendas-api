package com.josedev.vendasapi.services;

import com.josedev.vendasapi.database.repositories.PaymentFormRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentFormService {

    private final PaymentFormRepository paymentFormRepository;



}
