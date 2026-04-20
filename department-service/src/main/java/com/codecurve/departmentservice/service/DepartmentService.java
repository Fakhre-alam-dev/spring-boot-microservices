package com.codecurve.departmentservice.service;

import com.codecurve.departmentservice.dto.DepartmentDto;

public interface DepartmentService {
    public DepartmentDto saveDepartment(DepartmentDto departmentDto);
    public DepartmentDto getDepartmentByCode(String departmentCode);
}
