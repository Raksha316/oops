package com.rakshaa;

class X {
    void m1() {
        System.out.println("m1 method inside the class  X");
    }
}

class Y extends X {
    void m1() {
        System.out.println("m1 method inside the class Y");
    }
}

public class MethodOverriding {
    public static void main(String[] args) {
        Y a1 = new Y();
        a1.m1();   
    }
}
