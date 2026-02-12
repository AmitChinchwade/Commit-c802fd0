package com.methodoverloading;


public class Calculated {
	public int multiply(int a, int b) {
		return a * b;
	}

	public int multiply(int a, int b, int c) {
		return a * b * c;
	}

	public static void main(String args[]) {
		Calculated c2 = new Calculated();
		int a = c2.multiply(2, 2);
		System.out.println("Multiply of two number is " + a);
		int b = c2.multiply(2, 2, 2);
		System.out.println("Multiply of three number is " + b);
	}
}