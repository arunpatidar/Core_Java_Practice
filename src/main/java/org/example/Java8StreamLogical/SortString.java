package org.example.Java8StreamLogical;

import java.util.List;
import java.util.stream.Stream;

public class SortString {
    public static void main(String[] args) {
        List<String> str = List.of("dsf","rtyr","attr","rerds","av");
        //Normal Sorting
        //str.stream().sorted().forEach(System.out::println);

        //Reverse Order Sorting
        //str.stream().sorted(Comparator.reverseOrder()).forEach(System.out::println);

        /*boolean hasEven = Stream.of(1, 7, 3).anyMatch(x -> x % 2 == 0); // true
        System.out.println("hasEven------------- " +hasEven);*/

    }
}
