package org.example.Thread;

import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;

public class ExecutorDemo {
    public static void main(String[] args) {
        try{
        ExecutorService executor = Executors.newSingleThreadExecutor();

        Callable<String> task = () -> {
            return "Thread result using Callable";
        };

        Future<String> future = executor.submit(task);
        System.out.println(future.get()); // Blocks until result is available
        executor.shutdown();

    } catch (Exception e) {
            e.printStackTrace();
        }
}
}