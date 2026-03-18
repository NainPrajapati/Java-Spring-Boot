package com.onerivet.repository;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import com.onerivet.model.entity.Employee;

@Repository
public class EmployeeRepository {
	
	@Autowired
	private JdbcTemplate jdbcTemplate;
	
	public int insert(Employee employee) {
		String sql = "insert into employees(name,email,department,salary) values(?, ?, ?, ?)";
		
		return jdbcTemplate.update(sql,employee.getName(), employee.getEmail(), employee.getDepartment(), employee.getSalary());
		
	}
	
	public List<Employee> findAll(){
		return jdbcTemplate.query("select * from employees", new BeanPropertyRowMapper<>(Employee.class));
	}

	
	public int update(Employee emp, Long id) {
	    String sql = "update employees set name = ?, email = ?, department = ?, salary = ? where id = ?";
	    return jdbcTemplate.update(sql, emp.getName(), emp.getEmail(), emp.getDepartment(), emp.getSalary(), id);
	}

	public int deleteById(Long id) {
	    String sql = "delete from employees where id = ?";
	    return jdbcTemplate.update(sql, id);
	}
	
	public Employee findById(Long id) {
		String sql = "select * from employees where id = ?";
		try {
			return jdbcTemplate.queryForObject(sql, new BeanPropertyRowMapper<>(Employee.class),id);
		}catch(EmptyResultDataAccessException e) {
			return null;
		}
	}
}
