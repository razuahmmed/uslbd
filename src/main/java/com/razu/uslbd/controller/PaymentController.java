package com.razu.uslbd.controller;

import com.razu.uslbd.enity.Payment;
import com.razu.uslbd.requst.PaymentReq;
import com.razu.uslbd.service.PaymentService;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Tag(name = "PAYMENT", description = "Payment Api")
@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    public ResponseEntity<Payment> payments(@RequestBody @Valid PaymentReq req) {
        var pay = paymentService.payments(req);
        return ResponseEntity.ok(pay);
    }
}