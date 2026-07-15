package com.advanced.serialization;


import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;


public class DeserializeDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 try {

	            FileInputStream fileInputStream =
	                    new FileInputStream("student.ser");

	            ObjectInputStream objectInputStream =
	                    new ObjectInputStream(fileInputStream);

	            Student student = (Student) objectInputStream.readObject();

	            objectInputStream.close();
	            fileInputStream.close();

	            System.out.println("Student object deserialized successfully.");

	            System.out.println(student);

	        } catch (IOException | ClassNotFoundException e) {

	            e.printStackTrace();

	        }

	}

}
