package com.example.employee.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.*;

import com.example.employee.model.Employee;
import com.example.employee.repository.EmployeeRepo;

@Service
public class EmployeeService {
	
	private final EmployeeRepo emprepo;

	public EmployeeService(EmployeeRepo emprepo) {
		super();
		this.emprepo = emprepo;
	}
	
	public Page<Employee> getEmployeewithHighSalary(int page, int size){
		
		Pageable pageable = PageRequest.of(page, size, Sort.by("name").ascending());
		
		return emprepo.findBySalaryGreaterThan(50000, pageable);
		
	}
	public Employee addEmployee(Employee emp) {
		return emprepo.save(emp);
	}
	
	public Page<Employee> getHighSalaryEmployees(Double salary, int page, int size, String sortBy, String direction) {
	        Sort sort = direction.equalsIgnoreCase("desc") ?
	                    Sort.by(sortBy).descending() :
	                    Sort.by(sortBy).ascending();
	        Pageable pageable = PageRequest.of(page, size, sort);
	        return emprepo.findBySalaryGreaterThan(salary, pageable);
	    }

}
