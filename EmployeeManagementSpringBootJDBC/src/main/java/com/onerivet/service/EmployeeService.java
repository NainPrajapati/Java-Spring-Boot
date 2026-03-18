package com.onerivet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.onerivet.model.entity.Employee;
import com.onerivet.repository.EmployeeRepository;

@Service
public class EmployeeService {
	
	@Autowired
	private EmployeeRepository repository;
	
	public String addEmployee(Employee employee) {
		
		if(employee.getSalary()<0) {
			return "Error: Salary cannot be negative!..";
		}
		int result = repository.insert(employee);
        return result > 0 ? "Employee saved successfully!" : "Failed to save employee.";
        
	}
	
	public List<Employee> getAllEmployees() {
        return repository.findAll();
    }
	
	public String updateEmployee(Employee emp, Long id) {
	    int result = repository.update(emp, id);
	    return result > 0 ? "Employee updated successfully!" : "Update failed. ID not found.";
	}

	public String deleteEmployee(Long id) {
	    int result = repository.deleteById(id);
	    return result > 0 ? "Employee deleted successfully!" : "Delete failed. ID not found.";
	}
	
	
	public Employee getEmployeeById(long id) {
		Employee employee = repository.findById(id);
		if(employee == null) {
			System.out.println("Employee with ID : "+id+" Not Found!!...");
		}
		return employee;
	}

}
