package com.advanced.project;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class StudentManagementSystem {

    public static void main(String[] args) {

        List<StudentRecord> students = new ArrayList<>();

        Thread t1 = new Thread(() ->
                students.add(new StudentRecord(101, "Rahul", 92.5)));

        Thread t2 = new Thread(() ->
                students.add(new StudentRecord(102, "Alice", 88.0)));

        Thread t3 = new Thread(() ->
                students.add(new StudentRecord(103, "Bob", 95.0)));

        t1.start();
        t2.start();
        t3.start();

        try {

            t1.join();
            t2.join();
            t3.join();

        } catch (InterruptedException e) {

            e.printStackTrace();

        }

        students.sort(Comparator.comparing(StudentRecord::getMarks));

        System.out.println("Student Records");

        students.forEach(System.out::println);

    }

}

class StudentRecord {

    private int id;
    private String name;
    private double marks;

    public StudentRecord(int id, String name, double marks) {

        this.id = id;
        this.name = name;
        this.marks = marks;

    }

    public double getMarks() {

        return marks;

    }

    @Override
    public String toString() {

        return "Student [id=" + id +
                ", name=" + name +
                ", marks=" + marks + "]";

    }

}