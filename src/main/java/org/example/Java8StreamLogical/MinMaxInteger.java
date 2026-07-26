package org.example.Java8StreamLogical;

import java.util.Comparator;
import java.util.List;

public class MinMaxInteger {
    public static void main(String[] args) {
        System.out.println("Hello Cagpemini !!");
        List<Integer> numbers = List.of(3, 7, 7, 8, 54, 4, 6, 7, 3, 6, 435, 45);
        int max = numbers.stream().max(Integer::compareTo).get();
        System.out.println("max-----"+max);
        var Min = numbers.stream().min(Integer::compareTo).get();
        System.out.println("Min----" + Min);
    }
}
