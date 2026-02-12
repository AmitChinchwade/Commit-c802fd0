package com.methodoverloading;


public class Student {
	String name;

	
	Student() {
		System.out.println("This is default constructor of student class");
	}

	Student(String name) {
		this.name = name;
		System.out.println("Student name is " + this.name);

	}

	public static void main(String args[]) {
		Student s  = new Student("Ajay Chinchwade");
		Student s1 = new Student("Amit Chinchwade");

	}
}