package com.rakshaa;

class I{
	void m1(int a, int b) {
		System.out.println("Addition of two numbers is :" +(a+b));
	}
	
	void m1(int a, int b, int c) {
		System.out.println("multiplication of three numbers is :" + (a*b*c));
	}
}
public class MethodOverloading {
	public static void main(String[] args) {
		I a1 = new I();
		
		a1.m1(10,20);
		
		a1.m1(10, 10, 10);
		
	}	
	
}
//the overloading 