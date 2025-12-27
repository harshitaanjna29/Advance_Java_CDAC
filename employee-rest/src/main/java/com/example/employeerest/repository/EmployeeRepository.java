package com.example.employeerest.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.employeerest.model.Employee;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {
}
