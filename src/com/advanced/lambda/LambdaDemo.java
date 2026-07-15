package com.advanced.lambda;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class LambdaDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 // Functional Interface using Lambda
        MyInterface message = text -> System.out.println(text);

        message.display("Welcome to Java Lambda Expressions");

        // Student List
        List<Student> students = new ArrayList<>();

        students.add(new Student(101, "Rahul", 92.5));
        students.add(new Student(102, "Alice", 88.0));
        students.add(new Student(103, "Bob", 95.0));

        // Sort by Marks
        Collections.sort(students,
                Comparator.comparing(Student::getMarks));

        System.out.println("\nStudents Sorted by Marks:");

        students.forEach(student -> System.out.println(student));

	}

}
