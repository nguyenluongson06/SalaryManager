package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;

@Entity
@Table(name = "salaries")
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Salary {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private BigDecimal baseSalary;
    @Column(nullable = false)
    private BigDecimal allowance;
    @Column(nullable = false)
    private BigDecimal personalIncomeTax;
    @Column(nullable = false)
    private BigDecimal insurance;
    @Column(nullable = false)
    private BigDecimal netSalary;
    @OneToOne
    @JoinColumn(name = "employee_id", referencedColumnName = "id")
    private Employee employee;
    @PrePersist
    @PreUpdate
    public void calculateNetSalary() {
        this.personalIncomeTax = baseSalary.multiply(BigDecimal.valueOf(0.1));
        this.insurance = BigDecimal.valueOf(600000);
        this.netSalary = baseSalary.add(allowance)
                .subtract(personalIncomeTax)
                .subtract(insurance);
    }
}

