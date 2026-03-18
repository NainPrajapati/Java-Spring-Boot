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
	
	public List<Employee> getAll(){
		return repository.findAll();
	}
	
	public Employee getById(Long id) {
		return repository.getById(id);
	}
	
	public void addEmployee(Employee employee) {
		repository.addEmployee(employee.getName(), employee.getEmail(), employee.getDepartment(), employee.getSalary());
	}
	
	public void updateEmploye(Employee employee, Long id) {
		repository.updateEmployee(employee.getName(), employee.getEmail(), employee.getDepartment(), employee.getSalary(), id);
	}
	
	public void deleteEmployee(Long id) {
		repository.deleteEmployee(id);
	}
	
}
