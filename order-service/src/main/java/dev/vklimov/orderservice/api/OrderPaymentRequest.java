package dev.vklimov.orderservice.api;

import dev.vklimov.api.http.payment.PaymentMethod;

public record OrderPaymentRequest(
        PaymentMethod paymentMethod
) {}
