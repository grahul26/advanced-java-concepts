package com.advanced.jdbc;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class StudentDAO {

	 public void insertStudent(Student student) {

	        String query = "INSERT INTO Student(id, name, marks) VALUES (?, ?, ?)";

	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(query)) {

	            statement.setInt(1, student.getId());
	            statement.setString(2, student.getName());
	            statement.setDouble(3, student.getMarks());

	            statement.executeUpdate();

	            System.out.println("Student Inserted Successfully.");

	        } catch (SQLException e) {

	            e.printStackTrace();

	        }

	    }

	    public void updateStudent(Student student) {

	        String query = "UPDATE Student SET name=?, marks=? WHERE id=?";

	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(query)) {

	            statement.setString(1, student.getName());
	            statement.setDouble(2, student.getMarks());
	            statement.setInt(3, student.getId());

	            statement.executeUpdate();

	            System.out.println("Student Updated Successfully.");

	        } catch (SQLException e) {

	            e.printStackTrace();

	        }

	    }

	    public void deleteStudent(int id) {

	        String query = "DELETE FROM Student WHERE id=?";

	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(query)) {

	            statement.setInt(1, id);

	            statement.executeUpdate();

	            System.out.println("Student Deleted Successfully.");

	        } catch (SQLException e) {

	            e.printStackTrace();

	        }

	    }

	    public void displayStudents() {

	        String query = "SELECT * FROM Student";

	        try (Connection connection = DBConnection.getConnection();
	             PreparedStatement statement = connection.prepareStatement(query);
	             ResultSet resultSet = statement.executeQuery()) {

	            while (resultSet.next()) {

	                System.out.println(
	                        resultSet.getInt("id") + " "
	                                + resultSet.getString("name") + " "
	                                + resultSet.getDouble("marks"));

	            }

	        } catch (SQLException e) {

	            e.printStackTrace();

	        }

	    }

}
