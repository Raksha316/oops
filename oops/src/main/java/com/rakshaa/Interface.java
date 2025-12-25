package com.rakshaa;

interface I4{
	void m1();	
}

class A4 implements I4{
	public void m1 () {
		System.out.println("m1 method");
	}
	
}
public class Interface {
	public static void main(String[] args) {
		A4 a4 =  new A4();
	}

}
