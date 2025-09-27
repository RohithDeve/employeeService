package com.ems.employeeService.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ems.employeeService.Service.EmployeeService;
import com.ems.employeeService.dto.EmployeeResponse;
import com.ems.employeeService.dto.EmployeeResponse;
import com.ems.employeeService.entity.Employee;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

    private final EmployeeService service;

    public EmployeeController(EmployeeService service) {
        this.service = service;
    }

    @PostMapping
    public Employee save(@RequestBody Employee employee) {
        System.out.println("Incoming Request: " + employee);

        return service.save(employee);	
    }

    @GetMapping
    public List<Employee> getAll() {
        return service.getAll();
    }

//    @GetMapping("/{id}")
//    public Employee getById(@PathVariable Long id) {
//        return service.getById(id);
//    }
//    
    
    @GetMapping("/{id}")
    public EmployeeResponse getById(@PathVariable Long id) {
        return service.getById(id);
    }
}
