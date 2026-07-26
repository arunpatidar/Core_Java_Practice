package org.example.Basic;

import java.lang.ref.SoftReference;

public class SoftRefrence implements Cloneable{
    public static void main(String[] args)  {
        System.out.println("hello---------");
try {
    // Create a strong reference
    String strongRef = new String("Strong Reference");

    // Create a soft reference to the same object
    SoftReference<String> softRef = new SoftReference<>(strongRef);

    // Clear the strong reference
    strongRef = null;


    // Attempt garbage collection
    System.gc();

    // Check if the object is still accessible
    if (softRef.get() != null) {
        System.out.println("Soft Reference is still holding the object: " + softRef.get());
    } else {
        System.out.println("Soft Reference has been garbage collected.");
    }
    if (strongRef != null) {
        System.out.println("strong Reference is still holding the object: " + strongRef);
    } else {
        System.out.println("strong Reference has been garbage collected.");
    }
} catch (Exception e) {
    //throw new RuntimeException(e);
    e.printStackTrace();
}
    }
}

