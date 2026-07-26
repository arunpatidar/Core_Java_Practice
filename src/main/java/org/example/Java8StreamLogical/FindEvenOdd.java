package org.example.Java8StreamLogical;

import java.util.Comparator;
import java.util.List;
import java.util.Map;

import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.partitioningBy;

public class FindEvenOdd {
    public static void main(String[] args) {

        List<Integer> number = List.of(4,6,7,8,9,7,1,2,8,5,4,0,3,0);

        List<Integer> filteredEvenNumber = number.stream().distinct().filter(i-> i%2 == 0).toList(); //Even
        System.out.println("filteredEvenNumber -------  "+filteredEvenNumber);

        List<Integer> filteredOddNumber = number.stream().distinct().filter(i->i%2 != 0).toList(); //Odd
        System.out.println("filteredOddNumber -------  "+filteredOddNumber);

        //Separation of Even and Odd
        List<List<Integer>> numberRes = number.stream().distinct().sorted(Comparator.reverseOrder()).collect(collectingAndThen(partitioningBy(i -> i % 2 == 0),
                        Map::values)).stream().toList();
        System.out.println(numberRes);

    }
}

