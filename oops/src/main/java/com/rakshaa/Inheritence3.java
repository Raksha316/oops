package com.rakshaa;
class E{
	
	void m1() {
		System.out.println("m1 method inside the class E");
	}
	
	void m2() {
		System.out.println("m2 method inside the class E");
	}
}

class F extends E{
	
	void m1() {
		System.out.println("m1 method inside the class F");
	}
}

public class Inheritence3 {
	public static void main(String[] args) {
		
		E aa = new F();
		aa.m1();
		aa.m2();

	}

}
