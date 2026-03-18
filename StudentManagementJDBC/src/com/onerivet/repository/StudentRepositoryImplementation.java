package com.onerivet.repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import com.onerivet.config.DBConnection;
import com.onerivet.model.Student;

public class StudentRepositoryImplementation implements StudentRepository {
	public void initializeDatabase() {
		
		String sql = "create table if not exists students ("
				+ "rollno serial primary key,"
				+ "name varchar(30),"
				+ "age integer,"
				+ "city varchar(10),"
				+ "marks integer)";
		
		try(Connection conn = DBConnection.getConnection();
			Statement statement = conn.createStatement()){
			
			statement.execute(sql);
			System.out.println("Table Created!!...");
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	public void save(Student student) {
		
		String sql = "insert into students (name,age,city,marks) values (?,?,?,?)";
		
		try(Connection conn = DBConnection.getConnection();
			PreparedStatement pstatement = conn.prepareStatement(sql)){

			pstatement.setString(1,student.getName());
			pstatement.setInt(2,student.getAge());
			pstatement.setString(3,student.getCity());
			pstatement.setInt(4,student.getMarks());
			
			pstatement.executeUpdate(); 
			
		}catch(Exception e) {
			System.err.println("Error saving student: " + e.getMessage());
		}
	}


	@Override
	public List<Student> findAll() {
		List<Student> students = new ArrayList<>();
		
		String sql = "select * from students order by rollno asc";
		
		try(Connection conn = DBConnection.getConnection();
			Statement statement = conn.createStatement();
			ResultSet result = statement.executeQuery(sql)){
			
			while(result.next()) {
				Student student = new Student();
				
				student.setRollNo(result.getInt("rollno"));
				student.setName(result.getString("name"));
	            student.setAge(result.getInt("age"));
	            student.setCity(result.getString("city"));
	            student.setMarks(result.getInt("marks"));
	            
	            students.add(student);
				
			}
			}catch(Exception e) {
				System.err.print("Error : Failed to Fetch Students!!..");
				e.printStackTrace();
			}
			return students;
	}

	 @Override
	    public Student findById(int rollNo) {
	        String sql = "SELECT * FROM students WHERE rollno = ?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pstatement = conn.prepareStatement(sql)) {
	            
	            pstatement.setInt(1, rollNo);
	            try (ResultSet result = pstatement.executeQuery()) {
	                if (result.next()) {
	                    return new Student(result.getInt("rollno"), result.getString("name"),result.getInt("age"), result.getString("city"), result.getInt("marks"));
	                }
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return null;
	    }

	    @Override
	    public int update(Student student) {
	        String sql = "UPDATE students SET name=?, age=?, city=?, marks=? WHERE rollno=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pstatement = conn.prepareStatement(sql)) {
	            
	            pstatement.setString(1, student.getName());
	            pstatement.setInt(2, student.getAge());
	            pstatement.setString(3, student.getCity());
	            pstatement.setInt(4, student.getMarks());
	            pstatement.setInt(5, student.getRollNo());
	            
	            return pstatement.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return 0;
	        }
	    }

	    @Override
	    public int delete(int rollNo) {
	        String sql = "DELETE FROM students WHERE rollno=?";
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pstatement = conn.prepareStatement(sql)) {
	            pstatement.setInt(1, rollNo);
	            return pstatement.executeUpdate();
	        } catch (SQLException e) {
	            e.printStackTrace();
	            return 0;
	        }
	    }
	    
	    @Override
	    public List<Student> findByName(String name) {
	        List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM students WHERE name ILIKE ?"; 
	        
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pstatement = conn.prepareStatement(sql)) {
	            
	            pstatement.setString(1, "%" + name + "%"); 
	            ResultSet result = pstatement.executeQuery();
	            
	            while (result.next()) {
	                list.add(new Student(
	                    result.getInt("rollno"), result.getString("name"),
	                    result.getInt("age"), result.getString("city"), result.getInt("marks")
	                ));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	    }

	    @Override
	    public List<Student> findByCity(String city) {
	        List<Student> list = new ArrayList<>();
	        String sql = "SELECT * FROM students WHERE city ILIKE ?";
	        
	        try (Connection conn = DBConnection.getConnection();
	             PreparedStatement pstatement = conn.prepareStatement(sql)) {
	            
	            pstatement.setString(1, "%" + city + "%");
	            ResultSet result = pstatement.executeQuery();
	            
	            while (result.next()) {
	                list.add(new Student(
	                    result.getInt("rollno"), result.getString("name"),
	                    result.getInt("age"), result.getString("city"), result.getInt("marks")
	                ));
	            }
	        } catch (SQLException e) {
	            e.printStackTrace();
	        }
	        return list;
	    }


}
