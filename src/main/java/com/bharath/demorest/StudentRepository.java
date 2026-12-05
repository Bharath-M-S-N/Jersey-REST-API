package com.bharath.demorest;


import java.util.ArrayList;
import java.util.List;
import java.sql.*;

public class StudentRepository {
	List<Student> students;
	
	Connection connect = null;
	
	public StudentRepository() {
		String url = "jdbc:mysql://localhost:3306/restdb";
		String user = "root";
		String password = "mysql123";
		try {
			Class.forName("com.mysql.jdbc.Driver");
			connect = DriverManager.getConnection(url, user, password);
			
			
		} catch (SQLException e) {
			e.printStackTrace();
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}
	
	public List<Student> getStudents() {
		
		List<Student> students = new ArrayList<>();
		String sql = "select * from students";
		
		try {
			Statement st = connect.createStatement();
			ResultSet rs = st.executeQuery(sql);
			
			while(rs.next()) {
				Student a = new Student();
				a.setId(rs.getInt(1));
				a.setName(rs.getString(2));
				a.setPoints(rs.getInt(3));
				
				students.add(a);
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return students;
	}
	
	public Student getStudent(int id) {
	
		
		String sql = "select * from students where id = " + id;
		Student a = new Student();
		
		try {
			Statement st = connect.createStatement();
			ResultSet rs = st.executeQuery(sql);
			
			if(rs.next()) {
				
				a.setId(rs.getInt(1));
				a.setName(rs.getString(2));
				a.setPoints(rs.getInt(3));
			}
			
		} catch (SQLException e) {
			
			e.printStackTrace();
		}
		
		return a;
	}
	
	public void create(Student a) {
		
		String sql = "insert into students(id, name, points) "
				+ "values(?, ?, ? )";
		
		try {
			
			PreparedStatement prepStat = connect.prepareStatement(sql);
			prepStat.setInt(1, a.getId());
			prepStat.setString(2, a.getName());
			prepStat.setInt(3, a.getPoints());
			
			int rowsAffected = prepStat.executeUpdate();
			
			System.out.println(rowsAffected);
			
		} catch (SQLException e) {
		
			e.printStackTrace();
		}
	}
	
	public void update(Student a) {
		String sql = "update students set name = ?, points = ? where id = ?";
		
		try {
			PreparedStatement prepStat = connect.prepareStatement(sql);
			prepStat.setString(1, a.getName());
			prepStat.setInt(2, a.getPoints());
			prepStat.setInt(3, a.getId());
			int rows = prepStat.executeUpdate();
			System.out.println((rows != 1)? "Update failed" : "Update success");
			
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	public void delete(int id) {
		String sql = "delete from students where id = ?";
		
		try {
			PreparedStatement prepStat = connect.prepareStatement(sql);
			prepStat.setInt(1, id);
			
			int rows = prepStat.executeUpdate();
			
			System.out.println((rows != 1)? "Delete failed" : "Delete success");
		} catch(SQLException e) {
			e.printStackTrace();
		}
	}
	
	
}
