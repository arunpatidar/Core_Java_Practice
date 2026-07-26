package org.example.Java8StreamLogical;

import java.util.*;

public class TwoDigitSum {
    public static void main(String[] args) {
        // Input list of integers
        List<Integer> numbers = Arrays.asList(10, 20, 30, 40, 50, 15, 35, 25);

        // Find and print pairs of numbers that sum up to 50
        numbers.stream().distinct().flatMap(x -> numbers.stream()
                .filter(y -> x + y == 50 && x < y).map(y -> new int[]{x,y})).forEach(pair -> System.out.println("Pair: " + pair[0] + ", " + pair[1]));

    }
}
