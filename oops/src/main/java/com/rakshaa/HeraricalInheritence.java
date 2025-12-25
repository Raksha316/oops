package com.rakshaa;
class J{
	int a = 10;
	
	void m1(){
		System.out.println("m1 method inside the class D");
		
	}
}

class K extends J{
	
}

class L extends J{
	
}
public class HeraricalInheritence {
	public static void main(String[] args) {
		K k1 = new K();
		   System.out.println(k1.a);
		k1.m1();
		
		L l1 = new L();
		   System.out.println(l1.a);
		l1.m1();	
	}
	
}	


