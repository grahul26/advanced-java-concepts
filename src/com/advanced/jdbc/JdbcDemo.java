package com.advanced.jdbc;

public class JdbcDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		StudentDAO studentDAO = new StudentDAO();

        // Insert Student
        Student student = new Student(101, "Rahul", 92.5);
        studentDAO.insertStudent(student);

        // Update Student
        Student updatedStudent = new Student(101, "Rahul Kumar", 95.0);
        studentDAO.updateStudent(updatedStudent);

        // Display Students
        System.out.println("\nStudent Records:");
        studentDAO.displayStudents();

        // Delete Student
        studentDAO.deleteStudent(101);

	}

}
