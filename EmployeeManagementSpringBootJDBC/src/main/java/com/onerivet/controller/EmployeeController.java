package com.onerivet.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.onerivet.model.entity.Employee;
import com.onerivet.service.EmployeeService;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController {
	
	@Autowired
	private EmployeeService service;
	
	@PostMapping("/add")
	public String addEmployee(@RequestBody Employee employee) {
		return service.addEmployee(employee);
	}
	
	@GetMapping("/get")
	public List<Employee> getAll(){
		return service.getAllEmployees();
	}
	
	
	
	@PutMapping("/{id}")
	public String updateEmployee(@RequestBody Employee employee, @PathVariable Long id) {
		return service.updateEmployee(employee, id);
	}
	
	@DeleteMapping("/{id}")
	public String deleteEmployee(@PathVariable Long id) {
		return service.deleteEmployee(id);
	}
	
	@GetMapping("/get/{id}")
	public Employee getById(@PathVariable Long id) {
		return service.getEmployeeById(id);
	}
}
