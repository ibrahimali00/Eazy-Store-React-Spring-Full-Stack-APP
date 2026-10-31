package com.eazybytes.eazybytes.service.imp;

import com.eazybytes.eazybytes.dto.PaymentIntentRequestDto;
import com.eazybytes.eazybytes.dto.PaymentIntentResponseDto;
import com.eazybytes.eazybytes.service.IPaymentService;
import com.stripe.exception.StripeException;
import com.stripe.model.PaymentIntent;
import com.stripe.param.PaymentIntentCreateParams;
import org.springframework.stereotype.Service;

@Service
public class PaymentServiceImp implements IPaymentService {
    @Override
    public PaymentIntentResponseDto createPaymentIntent(PaymentIntentRequestDto paymentIntentRequestDto) {

        try {
        PaymentIntentCreateParams params = PaymentIntentCreateParams.builder()
                .setAmount(paymentIntentRequestDto.amount())
                .setCurrency(paymentIntentRequestDto.currency())
                .addPaymentMethodType("card")
                .build();

         PaymentIntent paymentIntent =  PaymentIntent.create(params);
         return new PaymentIntentResponseDto( paymentIntent.getClientSecret());
        } catch (StripeException e) {
            throw new RuntimeException("Failed to create Payment Intent", e);
        }
    }
}
