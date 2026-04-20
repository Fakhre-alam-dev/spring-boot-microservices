package com.codecurve.employeeservice.service;

import com.codecurve.employeeservice.dto.EmployeeDto;

public interface EmployeeService {

public EmployeeDto saveEmployee(EmployeeDto employeeDto);

public EmployeeDto getEmployeeById(Long id);
}
