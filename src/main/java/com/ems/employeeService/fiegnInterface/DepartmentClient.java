package com.ems.employeeService.fiegnInterface;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import com.ems.employeeService.dto.Department;

@FeignClient(name="department-service")
public interface DepartmentClient {

    @GetMapping("/departments/{id}")
    Department getDepartmentById(@PathVariable("id") Long id);

}
