package com.example.employee.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.employee.model.Employee;

public interface EmployeeRepo extends JpaRepository<Employee, Long> {
	
	Page<Employee> findBySalaryGreaterThan(double salary, Pageable pageable);

}
