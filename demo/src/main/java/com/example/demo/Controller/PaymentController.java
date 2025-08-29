package com.example.springsalaryproject.controller;

import com.example.springsalaryproject.dto.HighestSalaryDTO;
import com.example.springsalaryproject.entity.Payment;
import com.example.springsalaryproject.service.PaymentService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {
    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/make/{employeeId}")
    public Payment makePayment(@PathVariable Long employeeId, @RequestParam double amount) {
        return paymentService.makePayment(employeeId, amount);
    }

    @GetMapping("/highest-salary")
    public HighestSalaryDTO getHighestSalaryEmployee() {
        return paymentService.getHighestSalaryEmployee();
    }
}
