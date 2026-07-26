package org.example.Basic;

public class StaticMethodDemo {
    public static void main(String[] args) {
        A1 a = null;
        a.getVal();
        B1 b = new B1();
        b.getVal();

    }
}
class A1
{
   // int x;
    public static void getVal()

    {
        System.out.println("Hello from A");
     //   System.out.println(++x);
    }

}
class B1 extends A1
{
    int y;
    //@override
    public static void getVal(){
        System.out.println("Hello from B");

    }
}
