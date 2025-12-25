package com.rakshaa;
class A1 {
    void m1() {
        System.out.println("This is class A");
    }
}

class B1 extends A1 {
    void m2() {
        System.out.println("This is class B");
    }
}

class C1 extends B1 {
    void m3() {
        System.out.println("This is class C");
    }
}

public class MultiLevelInheritence {
    public static void main(String[] args) {
        C1 obj = new C1();
        obj.m1(); // from class A
        obj.m2(); // from class B
        obj.m3(); // from class C
    }
}
