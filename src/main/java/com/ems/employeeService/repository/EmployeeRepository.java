package com.ems.employeeService.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ems.employeeService.entity.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Long> {

}
