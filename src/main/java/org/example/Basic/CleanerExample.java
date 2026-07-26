package org.example.Basic;
import java.lang.ref.Cleaner;
public class CleanerExample {

        private static final Cleaner cleaner = Cleaner.create();

        static class ManagedResource implements Runnable {
            @Override
            public void run() {
                System.out.println("Cleaning up resources...");
                // Perform resource cleanup (e.g., closing a file or socket)
            }
        }

        static class Resource {
            private final Cleaner.Cleanable cleanable;

            Resource() {
                this.cleanable = cleaner.register(this, new ManagedResource());
            }

            // Explicit cleanup method
            void close() {
                cleanable.clean();
            }
        }
            public static void main(String[] args) {
            CleanerExample.Resource resource = new CleanerExample.Resource();

            // Explicit cleanup (recommended)
            resource.close();

            // If close() is not called, Cleaner will handle cleanup when GC collects the object
        }

}
