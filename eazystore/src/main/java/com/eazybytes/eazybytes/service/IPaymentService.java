package com.eazybytes.eazybytes.service;

import com.eazybytes.eazybytes.dto.PaymentIntentRequestDto;
import com.eazybytes.eazybytes.dto.PaymentIntentResponseDto;

public interface IPaymentService {

    PaymentIntentResponseDto createPaymentIntent(PaymentIntentRequestDto paymentIntentRequestDto);
}
