package com.onerivet.service;

import java.util.List;

import com.onerivet.model.Student;

public interface StudentService {
	void startUp(); // Initializes DB
    String registerStudent(Student student);
    List<Student> getAllStudents();
    Student getStudentById(int rollNo);
    String modifyStudent(Student student);
    String removeStudent(int rollNo);
	List<Student> searchByName(String name);
	List<Student> searchByCity(String city);
	
}
