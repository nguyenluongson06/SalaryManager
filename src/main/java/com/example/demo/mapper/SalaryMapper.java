package com.example.demo.mapper;

import com.example.demo.dto.EmployeeDto;
import com.example.demo.dto.SalaryDto;
import com.example.demo.entity.Employee;
import com.example.demo.entity.Salary;
import org.springframework.beans.BeanUtils;

public class SalaryMapper {
    public static SalaryDto toDto(Salary salary) {
        SalaryDto dto = new SalaryDto();
        BeanUtils.copyProperties(salary, dto);
        return dto;
    }

    public static Salary toEntity(SalaryDto dto) {
        Salary salary = new Salary();
        BeanUtils.copyProperties(dto, salary);
        return salary;
    }
}
