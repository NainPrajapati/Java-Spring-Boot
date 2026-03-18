package com.onerivet;

import java.util.List;
import java.util.Scanner;

import com.onerivet.model.Student;
import com.onerivet.service.StudentService;
import com.onerivet.service.StudentServiceImplementation;

public class MainApplication {
	public static void main(String[] args) {
		
		StudentService service = new StudentServiceImplementation();
        service.startUp();
		
		Scanner scan = new Scanner(System.in);
		
		while (true) {

            System.out.println("\n==== STUDENT MANAGEMENT SYSTEM ====");
            System.out.println("1. Add Student");
            System.out.println("2. View All Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Search Student By Roll No.");
            System.out.println("6. Search by Name");
            System.out.println("7. Search by City");
            System.out.println("0. Exit");

            System.out.print("Choose option: ");
            String input = scan.nextLine();
            
            int choice;
            
            try {
            	choice = Integer.parseInt(input);
            }catch(NumberFormatException e) {
            	System.out.println("Invalid Choice!!.. Please Enter a valid Number.");
            	continue;
            }

            try {

                switch (choice) {
                
                case 1:
                    System.out.print("Name: ");  String name = scan.nextLine();
                    System.out.print("Age: ");   int age = Integer.parseInt(scan.nextLine());
                    System.out.print("City: ");  String city = scan.nextLine();
                    System.out.print("Marks: "); int marks = Integer.parseInt(scan.nextLine());
                    
                    Student newS = new Student(0, name, age, city, marks);
                    System.out.println(service.registerStudent(newS));
                    break;
                    
                case 2:
                    List<Student> list = service.getAllStudents();
                    if (list.isEmpty()) System.out.println("No records found.");
                    else {
                        System.out.printf("%-5s %-20s %-5s %-15s %-5s\n", "Roll", "Name", "Age", "City", "Marks");
                        System.out.println("-------------------------------------------------------");
                        for (Student s : list) {
                            System.out.printf("%-5d %-20s %-5d %-15s %-5d\n", 
                                s.getRollNo(), s.getName(), s.getAge(), s.getCity(), s.getMarks());
                        }
                    }
                    break;
	                    
	                case 3:
	                    System.out.print("Roll No to Update: "); int uId = Integer.parseInt(scan.nextLine());
	                    System.out.print("New Name: "); String uName = scan.nextLine();
	                    System.out.print("New Age: ");  int uAge = Integer.parseInt(scan.nextLine());
	                    System.out.print("New City: "); String uCity = scan.nextLine();
	                    System.out.print("New Marks: "); int uMarks = Integer.parseInt(scan.nextLine());
	                    
	                    System.out.println(service.modifyStudent(new Student(uId, uName, uAge, uCity, uMarks)));
	                    break;
	                    
	                case 4:
	                    System.out.print("Roll No to Delete: "); int dId = Integer.parseInt(scan.nextLine());
	                    System.out.println(service.removeStudent(dId));
	                    break;

	                case 5:
	                	System.out.print("Enter Roll No to Search: "); 
	                    try {
	                        int sId = Integer.parseInt(scan.nextLine());
	                        Student found = service.getStudentById(sId);
	                        
	                        if (found != null) {
	                            System.out.println("\n--- SEARCH RESULT ---");
	                            System.out.printf("%-10s %-20s %-5s %-15s %-5s\n", "RollNo", "Name", "Age", "City", "Marks");
	                            System.out.println("------------------------------------------------------------");
	                            
	                            System.out.printf("%-10d %-20s %-5d %-15s %-5d\n", 
	                                found.getRollNo(), 
	                                found.getName(), 
	                                found.getAge(), 
	                                found.getCity(), 
	                                found.getMarks());
	                        } else {
	                            System.out.println("Error: No student found with Roll No " + sId);
	                        }
	                    } catch (NumberFormatException e) {
	                        System.out.println("Invalid input! Please enter a numeric Roll Number.");
	                    }
	                    break;
	                    
	                case 6:
	                	 System.out.print("Enter Name: ");
	                     String sName = scan.nextLine();
	                     List<Student> resultsName = null;
	                     resultsName = service.searchByName(sName);
	                     if (resultsName != null && !resultsName.isEmpty()) {
	                         System.out.printf("\n%-10s %-20s %-5s %-15s %-5s\n", "RollNo", "Name", "Age", "City", "Marks");
	                         System.out.println("------------------------------------------------------------");
	                         for (Student s : resultsName) {
	                             System.out.printf("%-10d %-20s %-5d %-15s %-5d\n", 
	                                 s.getRollNo(), s.getName(), s.getAge(), s.getCity(), s.getMarks());
	                         }
	                     } else {
	                         System.out.println("No matching students found.");
	                     }
	                     break;
	                     
	                case 7:
	                	System.out.print("Enter City: ");
	                    String sCity = scan.nextLine();
	                    List<Student> resultsCity = null;
	                    resultsCity = service.searchByCity(sCity);
	                    if (resultsCity != null && !resultsCity.isEmpty()) {
	                        System.out.printf("\n%-10s %-20s %-5s %-15s %-5s\n", "RollNo", "Name", "Age", "City", "Marks");
	                        System.out.println("------------------------------------------------------------");
	                        for (Student s : resultsCity) {
	                            System.out.printf("%-10d %-20s %-5d %-15s %-5d\n", 
	                                s.getRollNo(), s.getName(), s.getAge(), s.getCity(), s.getMarks());
	                        }
	                    } else {
	                        System.out.println("No matching students found.");
	                    }
	                    break;

	                    
	                    
	                case 0:
	                    System.out.println("Exiting application...");
	                    scan.close();
	                    System.exit(0);
	                    break;
	                default:
	                    System.out.println("Invalid choice!");
                
                }
            } catch (Exception e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
                
	}

}
