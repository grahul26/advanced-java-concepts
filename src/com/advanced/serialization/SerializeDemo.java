package com.advanced.serialization;

import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;

public class SerializeDemo {

	public static void main(String[] args) {
		
		
		 Student student = new Student(101, "Rahul", 92.5, "rahul123");

	        try {

	            FileOutputStream fileOutputStream =
	                    new FileOutputStream("student.ser");

	            ObjectOutputStream objectOutputStream =
	                    new ObjectOutputStream(fileOutputStream);

	            objectOutputStream.writeObject(student);

	            objectOutputStream.close();
	            fileOutputStream.close();

	            System.out.println("Student object serialized successfully.");

	        } catch (IOException e) {

	            e.printStackTrace();

	        }


	}

}
