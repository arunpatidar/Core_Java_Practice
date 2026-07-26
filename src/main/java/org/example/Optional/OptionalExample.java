package org.example.Optional;

import java.util.List;
import java.util.Optional;

public class OptionalExample {
    public static void main(String[] args) {
        try{
        Optional<String> optionalValue = Optional.ofNullable(null);
        Optional<String> optionalValue1 = Optional.of(null);
        System.out.println("------------- "+optionalValue1.get());
// Demonstrate ifPresentOrElse()
        optionalValue.ifPresentOrElse(
                System.out::println,
                () -> System.out.println("Value not present")
        );

// Demonstrate or()
        Optional<String> optionalNewValue = optionalValue.or(() -> Optional.of("Fallback Value"));
        System.out.println(optionalNewValue.get());

// Demonstrate stream()
        List<String> values = optionalValue.stream().toList();
        System.out.println(values);

    } catch (Exception e) {
            e.printStackTrace();
        }
}}