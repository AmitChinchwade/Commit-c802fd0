package com.methodoverloading;


public class Printer {

	public int print(int a) {
		System.out.println("integer =" + a);
		return a;
	}

	
	public String print(String a) {
		System.out.println("String =" + a);
		return a;

	}

	
	public double print(double a) {
		System.out.println("double =" + a);
		return a;
	}

	public static void main(String args[]) {
		Printer p1 = new Printer();
		p1.print(8);
		p1.print("Amit");
		p1.print(345.98);

	}
}