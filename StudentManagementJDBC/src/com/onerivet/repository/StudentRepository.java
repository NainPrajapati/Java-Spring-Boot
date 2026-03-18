package com.onerivet.repository;

import java.util.List;

import com.onerivet.model.Student;

public interface StudentRepository {
	
	void initializeDatabase();
    void save(Student student);
    List<Student> findAll();
    Student findById(int rollNo);
    int update(Student student);
    int delete(int rollNo);
    List<Student> findByName(String name);
    List<Student> findByCity(String city);

}
