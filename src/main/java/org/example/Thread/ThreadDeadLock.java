package org.example.Thread;

public class ThreadDeadLock {
            private static final Object LOCK1 = new Object();
            private static final Object LOCK2 = new Object();

            public static void main(String[] args) {
                Thread t1 = new Thread(() -> {
                    synchronized (LOCK1) {
                        System.out.println("Thread 1: Holding LOCK1...");

                        try { Thread.sleep(100); } catch (InterruptedException e) {}

                        synchronized (LOCK2) {
                            System.out.println("Thread 1: Holding LOCK1 & LOCK2...");
                        }
                    }
                });

                Thread t2 = new Thread(() -> {
                    synchronized (LOCK2) {
                        System.out.println("Thread 2: Holding LOCK2...");

                        try { Thread.sleep(100); } catch (InterruptedException e) {}

                        synchronized (LOCK1) {  // Deadlock occurs because t1 has LOCK1
                            System.out.println("Thread 2: Holding LOCK2 & LOCK1...");
                        }
                    }
                });

                t1.start();
                t2.start();
            }
        }
