package org.example.Java8StreamLogical;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;

public class DuplicateLogic {
    public static void main(String[] args) {

        ////  Find duplicate int list using SET ////

        /* List<Integer> intList = List.of(-1,4,-3, 2, 0, 2);
        Set<Integer> set = new HashSet<>();
        Set<Integer> duplicateIntList = intList.stream().filter(s -> !set.add(s)).collect(Collectors.toSet());
        System.out.println("duplicate Int List using set -----  " + duplicateIntList); */



        ////  Find duplicate int list using Stream API ////

        /*List<Integer> result1 = List.of(-1,4,-3, 2, 0, 2);
        List<Integer> result = result1.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Count occurrences
                .entrySet().stream()
                .filter(entry -> entry.getValue() >1) // Keep only elements that appear once
                .map(Map.Entry::getKey) // Extract keys (unique numbers)
                .collect(Collectors.toList());

        System.out.println(result); // Output: [2]*/



        ////  Find First Repeated char using SET  ////

        /* String input = "Java articles are Awesome";
        Set<Character> set = new HashSet<>();
        char repeatedChar = input.chars().mapToObj(c -> (char) c).filter(c -> !set.add(c)).findFirst().orElse(null);
        System.out.println("First Repeated char is ------ "+ repeatedChar); */



        //// Convert array to a List and Find duplicate  ////

        /*  int[] inputArray = {1, 1, 2, 2, 3, 4, 5, 5, 6, 6};
            List<Integer> result = Arrays.stream(inputArray).boxed()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Count occurrences
                .entrySet().stream()
                .filter(entry -> entry.getValue() >1) // Keep only elements that appear once
                .map(Map.Entry::getKey) // Extract keys (unique numbers)
                .collect(Collectors.toList());
            System.out.println(result); // Output: [3, 4] */

        //// Find duplicate  ////

         /*List<String> list = List.of("111", "222", "222", "333", "444", "333", "555");
            List<String> result = list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Count occurrences
                .entrySet().stream()
                .filter(entry -> entry.getValue() >1) // Keep only elements that appear once
                .map(Map.Entry::getKey) // Extract keys (unique numbers)
                .toList();
            System.out.println(result);*/ // Output: [222, 333] */

        List<String> list = List.of("111", "222", "222", "333", "444", "333", "555");
        List<String> result = list.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Count occurrences
                .entrySet().stream()
                .filter(entry -> entry.getValue() >1) // Keep only elements that appear once
                .map(Map.Entry::getKey) // Extract keys (unique numbers)
                .toList();
        System.out.println(result);


        ////   Find First Repeated String   ////

        /* List<String> lst = List.of("arun", "kumar", "pune", "india", "arun", "pune");
        List<String> repeated = lst.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // group by string and count
                .entrySet().stream()
                .filter(entry -> entry.getValue() > 1) // filter duplicates
                .map(Map.Entry::getKey)
                .collect(Collectors.toList()); // collect repeated elements
        System.out.println("Repeated strings: " + repeated); */



        ////   Character Frequency    ////

        /* String name = "arunkumarpa tidarpunein diapune";
        Map<Character, Long> collected = name.chars()
                .mapToObj(ch -> (char) ch).filter(c -> c != ' ')
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Character Frequency ----- "+ collected); */



        ////   Worlds Frequency   ////

        /* List<String> names = Arrays.asList("rohit", "urmila", "rohit", "urmila", "ram", "sham", "sita", "gita");
        Map<String, Long> frequencyWords = names.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Worlds Frequency ------- "+ frequencyWords); */



        //// Find First Repeated Char  ////

        String input = "Java articles are Awesome";
        List<Character> repeatedChars = input.chars()
                .mapToObj(c -> (char) c)
                .filter(c -> c != ' ') // Optional: Ignore spaces
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting())) // Count chars
                .entrySet().stream()
                //.filter(entry -> entry.getValue() > 1) // Keep only once repeated chars
                // .filter(entry -> entry.getValue() = 1)    // Keep Non Repeated chars
                // .filter(entry -> entry.getValue() >2)     // Keep Non Repeated chars
                //.map(Map.Entry::getKey).findFirst().orElse(null);    //find first
                .map(Map.Entry::getKey).collect(Collectors.toList());   // Collect to a Set
        System.out.println("Repeated characters: " + repeatedChars);

    }
}
