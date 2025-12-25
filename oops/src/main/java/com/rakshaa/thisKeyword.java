package com.rakshaa;
class A2 {
	
	int id;
	String name;
	
	A2(int id, String name){
		this.id = id;
		this.name = name;
		
	}
	
	void show() {
		System.out.println("ID: " + this.id +", name: " + this.name );
	}
}

public class thisKeyword{
	public static void main(String[] args) {
		A2 a1 = new A2(1,"raksha");
		a1.show();
		
	}
	
}
