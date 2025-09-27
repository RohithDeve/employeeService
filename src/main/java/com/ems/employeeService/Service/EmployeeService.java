package com.ems.employeeService.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.ems.employeeService.dto.Department;
import com.ems.employeeService.dto.EmployeeResponse;
import com.ems.employeeService.entity.Employee;
import com.ems.employeeService.fiegnInterface.DepartmentClient;
import com.ems.employeeService.repository.EmployeeRepository;

@Service
public class EmployeeService {

    private final EmployeeRepository repository;
private final DepartmentClient departmentClient;
    
public EmployeeService(EmployeeRepository repository, DepartmentClient departmentClient) {
    this.repository = repository;
    this.departmentClient = departmentClient;
}
    
    public Employee save(Employee employee) {
        return repository.save(employee);
    }
    
    public List<Employee> getAll() {
        return repository.findAll();
    }

    
    
    public EmployeeResponse getById(Long id) {
        Employee employee = repository.findById(id).orElse(null);
        Department department = departmentClient.getDepartmentById(employee.getDepartmentId());

        return new EmployeeResponse(employee, department);

    }
}
