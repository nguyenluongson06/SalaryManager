package com.example.demo.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Builder
@AllArgsConstructor
@NoArgsConstructor
public class EmployeeCreateDto {
    private String employeeCode;
    private String fullName;
    private LocalDate onboardDate;
    private String status;
    private String position;

    private double baseSalary;
    private double allowance;

}

