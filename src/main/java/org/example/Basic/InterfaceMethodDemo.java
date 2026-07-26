package org.example.Basic;

public class InterfaceMethodDemo {
    public static void main(String[] args) {
        InterfaceMethodDemo obj = new InterfaceMethodDemo();

    }
}
@FunctionalInterface
interface A {
    //static void show() {
      ///  System.out.println("Interface A");
    //}
    void show1();
}

interface B {
    static void show() {
        System.out.println("Interface B");
    }
}
