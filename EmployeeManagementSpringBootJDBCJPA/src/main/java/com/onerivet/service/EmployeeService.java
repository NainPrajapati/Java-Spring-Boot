package com.onerivet.service;

import java.util.List;
import java.util.Optional;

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
	
	public Optional<Employee> getById(Long id) {
		return repository.findById(id);
	}
	
//	public void addEmployee(Employee employee) {
//		repository.addEmployee(employee.getName(), employee.getEmail(), employee.getDepartment(), employee.getSalary());
//	}
//	
//	public void updateEmploye(Employee employee, Long id) {
//		repository.updateEmployee(employee.getName(), employee.getEmail(), employee.getDepartment(), employee.getSalary(), id);
//	}
//	
//	public void deleteEmployee(Long id) {
//		repository.deleteEmployee(id);
//	}
	
	
	public Employee save(Employee employee) {
		return repository.save(employee);
	}
	
	public void delete(Long id) {
		repository.deleteById(id);
	}
	
	
	public Employee updateEmployee(Employee emp, Long id) {
	    if (repository.existsById(id)) {
	        emp.setId(id); 
	        return repository.save(emp);
	    }
	    return null;
	}
	
	
}
