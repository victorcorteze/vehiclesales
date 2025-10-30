package com.example.vehiclesales.controller;

import com.example.vehiclesales.service.ReservationService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/webhooks")
public class WebhookController {
    private final ReservationService svc;

    public WebhookController(ReservationService svc) {
        this.svc = svc;
    }

    @PostMapping("/payment")
    public ResponseEntity<Object> paymentWebhook(@RequestHeader(value = "X-PSP-Signature", required = false) String signature,
                                                 @RequestBody Map<String, Object> body) {

        var event = (String) body.get("event");
        var data = (Map<String, Object>) body.get("data");
        if ("payment.succeeded".equals(event) && data != null) {
            var reservationId = UUID.fromString((String) data.get("reservationId"));
            var pspRef = (String) data.get("pspReference");
            BigDecimal amount = data.get("amount") != null ? new BigDecimal(data.get("amount").toString()) : null;
            svc.handlePaymentWebhook(pspRef, reservationId, amount);
        }
        return ResponseEntity.ok(Map.of("status", "ok"));
    }
}