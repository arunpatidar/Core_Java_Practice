package org.example.Thread;

public class WaitNotifyNotifyAll {
    public static void main(String[] args) throws InterruptedException {
        SharedResource resource = new SharedResource();

        Runnable waitingTask = () -> resource.waitMethod();

        Thread t1 = new Thread(waitingTask, "Thread-1");
        Thread t2 = new Thread(waitingTask, "Thread-2");
        Thread t3 = new Thread(waitingTask, "Thread-3");

        t1.start();
        t2.start();
        t3.start();

        Thread.sleep(1000); // Give time for threads to start and wait

        // Uncomment one of the following to test:

         resource.notifyOneThread();  // Will wake up only one waiting thread
        //resource.notifyAllThreads();   // Will wake up all waiting threads
    }
}
class SharedResource {
    synchronized void waitMethod() {
        try {
            System.out.println(Thread.currentThread().getName() + " is waiting...");
            wait();  // Releases the lock and waits
            System.out.println(Thread.currentThread().getName() + " is notified and resumes!");
        } catch (InterruptedException e) {
            System.out.println(e);
        }
    }

    synchronized void notifyOneThread() {
        notify();  // Wakes up one waiting thread
        System.out.println("notify() called - one thread will be resumed.");
    }

    synchronized void notifyAllThreads() {
        notifyAll();  // Wakes up all waiting threads
        System.out.println("notifyAll() called - all threads will be resumed.");
    }
}
