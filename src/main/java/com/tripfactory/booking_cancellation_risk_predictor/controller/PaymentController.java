package com.tripfactory.booking_cancellation_risk_predictor.controller;

import com.tripfactory.booking_cancellation_risk_predictor.model.Payment;
import com.tripfactory.booking_cancellation_risk_predictor.model.PaymentStatus;
import com.tripfactory.booking_cancellation_risk_predictor.service.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {
    private final PaymentService paymentService;

    @PostMapping
    public Payment createPayment(@RequestBody Payment payment){

        return paymentService.savePayment(payment);
    }

    @PatchMapping("/{paymentId}")
    public Payment updatePayment(
            @PathVariable Long paymentId,
            @RequestParam int retryCount,
            @RequestParam PaymentStatus paymentStatus
    ) {
        return paymentService.updatePaymentStatus(paymentId, retryCount, paymentStatus);
    }
}
