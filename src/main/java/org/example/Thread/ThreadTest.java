package org.example.Thread;

public class ThreadTest implements Runnable {
    @Override
    public void run(){
        System.out.println("hello run");
    }
    public static void main(String[] args) {
        Runnable r = new ThreadTest();
        Thread t = new Thread(r);
        t.start();
        System.out.println("Current thread: " + t.getName());
    }
}
