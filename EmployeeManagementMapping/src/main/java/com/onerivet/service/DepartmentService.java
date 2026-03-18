package com.onerivet.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PostMapping;

import com.onerivet.model.entity.Department;
import com.onerivet.repository.DepartmentRepository;

@Service
public class DepartmentService {

	@Autowired
	private DepartmentRepository departmentRepository;
	
	public Department saveDepartment(Department department) {
		
		if (department.getEmployees() != null) {
            department.getEmployees().forEach(employee -> {
                employee.setDepartment(department); 
            });
        }
		
		return departmentRepository.save(department);
	}
	
	public List<Department> getAllDepartments(){
		return departmentRepository.findAll();
	}
	
	
	public Department updateDepartment(Long id, Department updatedDept) {
	    return departmentRepository.findById(id).map(dept -> {
	        dept.setName(updatedDept.getName());
	        if (updatedDept.getEmployees() != null) {
	            updatedDept.getEmployees().forEach(emp -> emp.setDepartment(dept));
	            dept.setEmployees(updatedDept.getEmployees());
	        }
	        return departmentRepository.save(dept);
	    }).orElseThrow(() -> new RuntimeException("Department not found"));
	}
	
	
	public void deleteDepartment(Long id) {
		if(!departmentRepository.existsById(id)) {
			throw new RuntimeException("Cannot Delete : Departemnt Not Found!!!...");
		}
		departmentRepository.deleteById(id);
	}
	
}
