package org.example.InterviewProgram.eInfochips;

public class InterviewProgram {
    public static void main(String[] args) {
        try{
        A a = null;
        a.getVal();
        B b = new B();
        b.getVal();
    } catch (Exception e) {
            e.printStackTrace();
        }
}}
class A
{
    int x;


    public static void getVal()

    {
        System.out.println("Hello from A");
    }

}
class B extends A
{
    int y;

    public static void getVal() {
        System.out.println("Hello from B");

    }
}
