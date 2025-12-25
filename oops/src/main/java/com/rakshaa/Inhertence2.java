package com.rakshaa;
class C{
	
	void m1() {
		System.out.println("m1 method inside the class A");
	}
}

class D extends C{
	
	void m1() {
		System.out.println("m1 method inside the class B");
	}
}

public class Inhertence2 {
	public static void main(String[] args) {
		
		C aa = new D();
		aa.m1();

	}

}
