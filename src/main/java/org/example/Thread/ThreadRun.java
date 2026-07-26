package org.example.Thread;

public class ThreadRun  {
    public static void main(String[] args) {
        Thread tr = new Thread(new MyTask());
        tr.start();
}
}
class MyTask extends Thread {

    public void run() {
        System.out.println("Thread is running...");
        try {
            Thread.sleep(2000); // Simulate some work
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted!");
        }
        System.out.println("Thread is finished.");
    }
    }
