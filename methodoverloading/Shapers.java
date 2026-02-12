package com.methodoverloading;


public class Shapers {

	public void draw(int radius) {
		System.out.println("draw a circle with radius " + radius);
	}


	
	public void draw(double side) {
		System.out.println("draw a square with sides " + side);
	}


	public static void main(String args[]) {
		Shapers sh = new Shapers();
		sh.draw(5);
		sh.draw(4.5);
	}
}