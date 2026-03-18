package com.onerivet.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.onerivet.model.entity.Employee;

import jakarta.transaction.Transactional;

@Repository
public interface EmployeeRepository extends JpaRepository<Employee,Long> {
	
//	@Query(value = "select * from employees",nativeQuery = true)
//	List<Employee> getAll();
//	
//	@Query(value = "select * from employees where id = ?1",nativeQuery = true)
//	Employee getById(Long id);
//	
//	@Modifying
//	@Transactional
//	@Query(value = "insert into employees (name, email, department, salary) values (?1, ?2, ?3, ?4)",nativeQuery = true)
//	void addEmployee(String name, String email, String department, Double salary);
//	
//	
//	@Modifying
//	@Transactional
//	@Query(value = "update employees set name= ?1, email = ?2, department = ?3, salary = ?4 where id = ?5",nativeQuery = true)
//	void updateEmployee(String name, String email, String department, Double salary, Long id);
//	
//	@Modifying
//    @Transactional
//    @Query(value = "delete from employees where id = ?1", nativeQuery = true)
//	void deleteEmployee(Long id);


}
