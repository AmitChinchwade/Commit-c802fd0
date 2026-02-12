package com.methodoverloading;


public class Numeber {

	public void maximum(int a, int b) {
		if (a > b) {
			System.out.println(a + " is maximum");
		} else {
			System.out.println(b + " is maximum");
		}
	}

	
	public void maximum(int a, int b, int c) {
		if (a > b && a > c) {
			System.out.println(a + " is maximum");
		} else if (b > a && b > c) {
			System.out.println(b + " is maximum");
		} else {
			System.out.println(c + " is maximum");
		}
	}

	
	public static void main(String args[]) {
		Numeber num = new Numeber();
		num.maximum(4, 8);
		num.maximum(8, 9, 10);
	}

}