package org.example.Java8StreamLogical;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class LongestAndSmallestString {
    public static void main(String[] args) {

        List<String> strings = Arrays.asList("apple", "banana", "cherry", "orange", "grape");
        String s = "Today is the happiest day of my life";

        String longestString = strings.stream().max(Comparator.comparingInt(String::length)).get();
        System.out.println("longest String -------" +longestString);

        String smallestString = strings.stream().min(Comparator.comparingInt(String::length)).get();
        System.out.println("Smallest String -------" +smallestString);

        String longestWord = Arrays.stream(s.split(" ")).max(Comparator.comparingInt(String::length)).get();
        System.out.println("Longest Word  -------" +longestWord);

        String smallestWord = Arrays.stream(s.split(" ")).min(Comparator.comparingInt(String::length)).get();
        System.out.println("Smallest Word  -------" +smallestWord);

    }
}

