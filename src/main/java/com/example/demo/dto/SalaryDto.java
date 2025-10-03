package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class SalaryDto {
    private Long id;
    private double baseSalary;
    private double allowance;
    private double personalIncomeTax;
    private double insurance;
    private double netSalary;
}

