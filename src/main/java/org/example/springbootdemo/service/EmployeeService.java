package org.example.springbootdemo.service;

import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;

import lombok.extern.slf4j.Slf4j;
import org.example.springbootdemo.entity.Employee;
import org.example.springbootdemo.repository.EmployeeRepository;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EmployeeService {
    private final EmployeeRepository employeeRepository;
    @PostConstruct
    public void init(){
        var employee= Employee.builder()
                .name("John")
                .position("Developer")
                .salary(BigDecimal.valueOf(1000))
                .build();
        employeeRepository.save(employee);

    }
}
