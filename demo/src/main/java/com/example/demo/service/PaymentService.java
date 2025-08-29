package com.example.demo.service;

import com.example.demo.dto.HighestSalaryDTO;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Payment;
import com.example.demo.repository.EmployeeRepository;
import com.example.demo.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentService {
    private final EmployeeRepository employeeRepository;
    private final PaymentRepository paymentRepository;

    public PaymentService(EmployeeRepository employeeRepository, PaymentRepository paymentRepository) {
        this.employeeRepository = employeeRepository;
        this.paymentRepository = paymentRepository;
    }

    public Payment makePayment(Long employeeId, double amount) {
        Optional<Employee> employee = employeeRepository.findById(employeeId);
        if (employee.isPresent()) {
            Payment payment = new Payment(amount, java.time.LocalDate.now(), employee.get());
            return paymentRepository.save(payment);
        }
        throw new RuntimeException("Employee not found!");
    }

    public HighestSalaryDTO getHighestSalaryEmployee() {
        List<Employee> employees = employeeRepository.findAll();
        return employees.stream()
                .max((e1, e2) -> Double.compare(e1.getSalary(), e2.getSalary()))
                .map(e -> new HighestSalaryDTO(e.getName(), e.getSalary()))
                .orElse(null);
    }
}
