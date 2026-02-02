package com.razu.uslbd.service;

import com.razu.uslbd.enity.Payment;
import com.razu.uslbd.requst.PaymentReq;

public interface PaymentService {
    Payment payments(PaymentReq req);
}