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

import com.onerivet.model.entity.Department;
import com.onerivet.service.DepartmentService;

@RestController
@RequestMapping("/api/departments")
public class DepartmentController {

	@Autowired
	private DepartmentService departmentService;
	
	@PostMapping
	public Department create(@RequestBody Department dept) {
		return departmentService.saveDepartment(dept);
	}
	
	@GetMapping
	public List<Department> getAll() {
	    return departmentService.getAllDepartments();
	}

	
	@PutMapping("/{id}")
	public Department update(@PathVariable Long id, @RequestBody Department department) {
	    return departmentService.updateDepartment(id, department);
	}

	// DELETE
	@DeleteMapping("/{id}")
	public String delete(@PathVariable Long id) {
	    departmentService.deleteDepartment(id);
	    return "Department with ID " + id + " and all its employees/addresses deleted successfully!";
	}
}
