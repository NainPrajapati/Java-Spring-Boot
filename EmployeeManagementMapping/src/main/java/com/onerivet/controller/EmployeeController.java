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
import com.onerivet.repository.EmployeeRepository;
import com.onerivet.service.EmployeeService;

@RestController
@RequestMapping("/api/employees")
public class EmployeeController {

	@Autowired
	private EmployeeService employeeService;
    @Autowired
    private EmployeeRepository employeeRepository;

	
	@PostMapping("/add")
	public Employee create(@RequestBody Employee emp) {
		return employeeService.saveEmployee(emp);
	}
	
	@GetMapping("/get")
	public List<Employee> getAll(){
		return employeeService.getAllEmployees();
	}
	
	 @PutMapping("/{id}")
	    public Employee updateEmployee(@PathVariable Long id, @RequestBody Employee updatedEmp) {
	        return employeeRepository.findById(id).map(emp -> {
	            emp.setName(updatedEmp.getName());
	            emp.setEmail(updatedEmp.getEmail());
	            // JPA handles address updates because of CascadeType.ALL
	            if(updatedEmp.getCurrentAddress() != null) emp.setCurrentAddress(updatedEmp.getCurrentAddress());
	            if(updatedEmp.getPermanentAddress() != null) emp.setPermanentAddress(updatedEmp.getPermanentAddress());
	            return employeeRepository.save(emp);
	        }).orElseThrow(() -> new RuntimeException("Employee not found"));
	    }

	    @DeleteMapping("/{id}")
	    public String deleteEmployee(@PathVariable Long id) {
	        employeeRepository.deleteById(id);
	        return "Employee deleted successfully!";
	    }
}
