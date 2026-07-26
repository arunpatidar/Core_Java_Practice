package org.example.Thread;

public class Interrupt {
    public static void main(String[] args) throws InterruptedException {
        Thread thread = new Thread(new InterruptTask());
        thread.start();

        Thread.sleep(2000);

        thread.interrupt();  // Sends interruption signal
        thread.join();
        System.out.println(thread.getName());
    }
}
class InterruptTask implements Runnable {
    public void run() {
        while (!Thread.currentThread().isInterrupted()) {
            System.out.println("Running...");
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                System.out.println("Thread interrupted during sleep.");
                break;
            }
        }
        System.out.println("Graceful shutdown.");
    }
}