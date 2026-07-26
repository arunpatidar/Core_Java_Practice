package org.example.Java8StreamLogical;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Collectors.*;


public class CharacterAndWorldsFrequency {
    public static void main(String[] args) {

        // Character Frequency
        String name = "arunkumarpa tidarpunein diapune";
        Map<Character, Long> collected = name.chars()
                .mapToObj(ch -> (char) ch).filter(c -> c != ' ')
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Character Frequency ----- "+ collected);

        //Worlds Frequency
        List<String> names = Arrays.asList("rohit", "urmila", "rohit", "urmila", "ram", "sham", "sita", "gita");
        Map<String, Long> frequencyWords = names.stream()
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println("Worlds Frequency ------- "+ frequencyWords);
    }
}
