package com.rakshaa;
public class Encapsulation1 {
	private int a;
	
	public void setA(int a) {
	this.a = a;
	}
	
	public  int getA() {
		return a;
	}
	
	public static void main(String[] args) {
		
		Encapsulation1  e1 = new Encapsulation1();
		                e1.setA(10);
		                System.out.println(e1.getA());
	}

}
//10