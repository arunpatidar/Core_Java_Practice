package org.example.Java8StreamLogical;
import java.util.Arrays;
import java.util.List;
import java.util.OptionalDouble;

public class AverageOfNum {
    public static void main(String[] args) {
        List<Integer>num = Arrays.asList(4,6,8,5,14,16);
        OptionalDouble aveNum = num.stream().mapToDouble(Integer::doubleValue).average();
        System.out.println("Average aveNum :- " + aveNum);
    }
}

