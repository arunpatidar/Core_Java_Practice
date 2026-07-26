package org.example.Java8StreamLogical;

import java.util.List;
import java.util.stream.Collectors;

public class VowelFinder {
    public static void main(String[] args) {
        String input = "Hello Stream API World";

        List<Character> vowels = input
                .chars()  // convert to IntStream of Unicode values
                .mapToObj(c -> (char) c) // convert to Stream<Character>
                .filter(c -> "aeiou".indexOf(c) != -1) // filter vowels
                .collect(Collectors.toList());

        System.out.println("Vowels: " + vowels);
    }
}
