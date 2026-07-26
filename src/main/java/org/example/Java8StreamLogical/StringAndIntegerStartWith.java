package org.example.Java8StreamLogical;

import java.util.List;

public class StringAndIntegerStartWith {
    public static void main(String[] args) {
        List<String> str = List.of("arun", "amit", "ajay", "mohit","jay");
        str.stream().filter(s->s.startsWith("a")).forEach(System.out::println);

         List<Integer> num = List.of(835,9646,564,6,5646);
         List filterNumber=num.stream().map(s-> s+"")//convert to string
               .filter(s->s.startsWith("5")).toList();
        System.out.println(filterNumber);
    }
}

