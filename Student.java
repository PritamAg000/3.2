package com.example;

import org.springframework.beans.factory.annotation.Autowired;

public class Student {
    private String name;
    private Course course; // dependency

    public Student() {
        System.out.println("Student object created using default constructor");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Course getCourse() {
        return course;
    }

    @Autowired
    public void setCourse(Course course) {
        System.out.println("Setter Injection via @Autowired executed");
        this.course = course;
    }

    public void displayInfo() {
        System.out.println("Student Name: " + name);
        System.out.println(course);
    }
}
