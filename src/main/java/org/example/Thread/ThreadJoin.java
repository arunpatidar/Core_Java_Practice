package org.example.Thread;

public class ThreadJoin {
    public static void main(String[] args) {
        Thread thread1 = new Thread(() -> {
            System.out.println("Thread 1 started...");
            try {
                Thread.sleep(20000);  // Simulating work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 1 finished.");
        });

        Thread thread2 = new Thread(() -> {
            System.out.println("Thread 2 started...");
            try {
                Thread.sleep(20000);  // Simulating work
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread 2 finished.");
        });

        thread1.start();
        thread2.start();

        try {
            thread2.join();  // Main thread waits for thread1 to finish
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
        System.out.println("Main thread finished.");

    }
}
