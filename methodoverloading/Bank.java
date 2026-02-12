package com.methodoverloading;


public class Bank {

	public int deposit(int a) {
		System.out.println("this method return " + a);
		return a;
	}

	public double deposit(double a) {
		System.out.println("this method return " + a);
		return a;
	}

	public static void main(String args[]) {
		Bank b1 = new Bank();
		b1.deposit(500);
		b1.deposit(500.98);
	}
}