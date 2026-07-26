package org.example.Java8StreamLogical;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;
import java.util.function.Supplier;

public class Java8FunctionalInterface {
    public static void main(String[] args) {

// Consumer Functional Interface
        Consumer<Integer> consumer = (t) -> {
            System.out.println("This is example of Concumer Functional Interface Printing value :- " + t);
        };
        consumer.accept(10);
        List<String> list = Arrays.asList("Arun", "Antu", "Ajay", "Amit");
        list.stream().forEach(t -> System.out.println(t));
        System.out.println("===============================");

        for (String string : list) {
            System.out.println("This is for loop without stream---"+string);
        }



// Supplier Functional Interface
        Supplier<String> supplier = () -> "This is example of supplier";
        System.out.println(supplier.get());
        List<String> list1 = Arrays.asList("A", "B", "C", "D");
        System.out.println(list1.stream().findAny().orElseGet(supplier));
// if supplier is null then it will print "This is example of supplier"
        System.out.println("===============================");



// Predicate Functional Interface
        Predicate<Integer> predicate = t -> t % 2 == 0;
        System.out.println(predicate.test(20));
        List<Integer> list2=Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        list2.stream().filter(t -> t % 2 == 0).forEach(t -> System.out.println("Print even: " + t));
    }
}
