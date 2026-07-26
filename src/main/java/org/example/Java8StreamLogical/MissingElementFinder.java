package org.example.Java8StreamLogical;

import java.util.Arrays;
import java.util.stream.IntStream;

public class MissingElementFinder {
    public static void main(String[] args) {
        int[] array = {1, 2, 3, 4, 5, 6, 8};

        int min = Arrays.stream(array).min().orElse(0);
        int max = Arrays.stream(array).max().orElse(0);

        int missing = IntStream.rangeClosed(min, max)
                .filter(num -> Arrays.stream(array).noneMatch(x -> x == num))
                .findFirst()
                .orElse(-1); // -1 if no missing number found

        System.out.println("Missing number is: " + missing);
    }
}
