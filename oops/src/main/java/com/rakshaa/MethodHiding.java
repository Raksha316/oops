package com.rakshaa;

class Z {
    static void m1() {
        System.out.println("Parent static method");
    }
}

class Z1 extends Z {
    static void m1() {  
        System.out.println("Child static method");
    }
}

  
public class MethodHiding {
	public static void main(String[] args) {
        Z.m1();  
        Z1.m1();   
    }
}
