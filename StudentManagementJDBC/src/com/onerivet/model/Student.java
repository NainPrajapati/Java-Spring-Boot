package com.onerivet.model;

public class Student {
	private int rollNo;
	private String name;
	private int age;
	private String city;
	private int marks;
	
	public Student() {}
	
	public Student(int rollNo, String name, int age, String city, int marks) {
		this.rollNo = rollNo;
		this.name = name;
		this.age = age;
		this.city = city;
		this.marks = marks;
	}

	public int getRollNo() {
		return rollNo;
	}

	public void setRollNo(int rollNo) {
		this.rollNo = rollNo;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public int getMarks() {
		return marks;
	}

	public void setMarks(int marks) {
		this.marks = marks;
	}
	
	@Override
	public String toString() {
	    return "Student [Roll No: " + rollNo + 
	           ", Name: " + name + 
	           ", Age: " + age + 
	           ", City: " + city + 
	           ", Marks: " + marks + "]";
	}

	
}
