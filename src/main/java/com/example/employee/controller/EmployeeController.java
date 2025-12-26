package com.example.employee.controller;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import com.example.employee.model.Employee;
import com.example.employee.service.EmployeeService;

@RestController
public class EmployeeController {
	
	private EmployeeService empservice;

	public EmployeeController(EmployeeService empservice) {
		super();
		this.empservice = empservice;
	}
	
	@GetMapping("/api/employees")
	public Page<Employee> getHighSalaryEmployee(@RequestParam int page, @RequestParam int size){
		return empservice.getEmployeewithHighSalary(page, size);
	}
	
	@PostMapping("/api/employees")
    public Employee createEmployee(@RequestBody Employee employee) {
        return empservice.addEmployee(employee);
    }
	
	  // Pagination + sorting + salary filter
    @GetMapping("/api/employees/high-salary")
    public Page<Employee> highSalaryEmployees(
            @RequestParam Double salary,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction) {

        return empservice.getHighSalaryEmployees(salary, page, size, sortBy, direction);
    }
}
