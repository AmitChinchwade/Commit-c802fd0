package com.methodoverloading;

public class Animals {

	public void eat() {
		System.out.println("Animal consume food to be alive..!");
	}

	public void eat(String type) {
		System.out.println(type + " is a animal");
	}

	public static void main(String args[]) {
		Animals a = new Animals();
		a.eat();
		a.eat("dog");

	}
}