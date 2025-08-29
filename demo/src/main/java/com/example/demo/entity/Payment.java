package com.example.demo.entity;

import jakarta.persistence.*;
import java.time.LocalDate;

@Entity
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private double amount;
    private LocalDate date;

    @ManyToOne
    @JoinColumn(name = "employee_id")
    private Employee employee;

    public Payment() {}

    public Payment(double amount, LocalDate date, Employee employee) {
        this.amount = amount;
        this.date = date;
        this.employee = employee;
    }

    // Getters & Setters
}
