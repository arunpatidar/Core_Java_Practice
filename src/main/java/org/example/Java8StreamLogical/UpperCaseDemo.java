package org.example.Java8StreamLogical;

import java.util.List;
import java.util.stream.*;

public class UpperCaseDemo {
    public static void main(String[] args) {
        //String uppercase
        String names = "arun patidar";
        String upper = names.chars()                          // IntStream of char codes
                    .mapToObj(c -> (char) c)              // Convert int to Character
                    .map(Character::toUpperCase)              // Convert each to uppercase
                    .map(String::valueOf)                     // Convert Character to String
                    .collect(Collectors.joining());
        System.out.println("String uppercase ----- " +upper);

        //List of String uppercase
        List<String> names1 = List.of("aa","bb","cc","dd");
        List<String> nameLst = names1.stream()
                .map(String::toUpperCase).collect(Collectors.toList());
        System.out.println("String uppercase ------ " +nameLst);
    }
}
