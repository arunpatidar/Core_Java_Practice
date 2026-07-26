package org.example.Basic;

import java.util.Arrays;
import java.util.List;

public class ComparableComparator {
    public static void main(String[] args) {
        List<String> names = Arrays.asList("John", "Alice", "Bob");

        // Using Comparator with a lambda expression
        names.sort((a, b) -> a.compareTo(b));
        System.out.println("name ---- "+names);

    }
}
