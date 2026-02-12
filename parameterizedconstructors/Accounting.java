package com.parameterizedconstructors;

public class Accounting {
	int balance;

	Accounting() {
		this.balance = 1000;
		System.out.println("Balance1 =" + balance);
	}

	Accounting(int balance) {
		this.balance = balance;

	}

	public String toString() {
		return " Balance2 = " + balance;
	}

}