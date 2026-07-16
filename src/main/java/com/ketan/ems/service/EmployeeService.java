package com.ketan.ems.service;

import com.ketan.ems.dto.EmployeeDto;
import org.springframework.data.domain.Page;

public interface EmployeeService {



    EmployeeDto createEmployee(EmployeeDto employeeDto);
    EmployeeDto updateEmployee(Long id, EmployeeDto employeeDto);
    void deleteEmployee(Long id);
    EmployeeDto getEmployeeById(Long id);
    Page<EmployeeDto> getAllEmployees(int page, int size, String sortBy, String direction);


    
}
