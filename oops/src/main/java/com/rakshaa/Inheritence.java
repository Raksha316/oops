package com.rakshaa;
class A{
	int a = 10;
	int b = 20;
	void m1() {
		System.out.println("m1 method inside the class A");
	}
}

class B extends A{
	int c = 30;
	int d = 40;
	void m2() {
		System.out.println("m2 method inside the class B");
	}
}

public class Inheritence {
	public static void main(String[] args) {
		A a1 = new A();
		System.out.println(a1.a);
		System.out.println(a1.b);
		a1.m1();
		
		B b1 = new B();
		System.out.println(b1.c);
		System.out.println(b1.d);
		b1.m2();
		
		System.out.println(b1.a);
	}

}
