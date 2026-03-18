package com.onerivet.service;

import java.util.List;

import com.onerivet.model.Student;
import com.onerivet.repository.StudentRepository;
import com.onerivet.repository.StudentRepositoryImplementation;

public class StudentServiceImplementation implements StudentService{
	private StudentRepository repo = new StudentRepositoryImplementation();

    @Override
    public void startUp() {
        repo.initializeDatabase();
    }

    @Override
    public String registerStudent(Student s) {
        if (s.getMarks() < 0 || s.getMarks() > 100) return "Error: Marks must be 0-100.";
        repo.save(s);
        return "Success: Student registered.";
    }

    @Override
    public List<Student> getAllStudents() {
        return repo.findAll();
    }

    @Override
    public Student getStudentById(int rollNo) {
        return repo.findById(rollNo);
    }

    @Override
    public String modifyStudent(Student s) {
        int rows = repo.update(s);
        return (rows > 0) ? "Success: Student updated." : "Error: ID not found.";
    }

    @Override
    public String removeStudent(int rollNo) {
        int rows = repo.delete(rollNo);
        return (rows > 0) ? "Success: Student deleted." : "Error: ID not found.";
    }
    
    @Override
    public List<Student> searchByName(String name) {
        return repo.findByName(name);
    }

    @Override
    public List<Student> searchByCity(String city) {
        return repo.findByCity(city);
    }


}
