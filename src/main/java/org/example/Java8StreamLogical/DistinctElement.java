package org.example.Java8StreamLogical;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class DistinctElement {

    public static void main(String[] args)
    {
        // ArrayList with distinct int elements
        List<Integer> list = Arrays.asList(1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 7, 8);
        List<Integer> distinctElement = list.stream().distinct().toList();
        System.out.println("Distinct Element from ArrayList  ------ " + distinctElement);

        // ArrayList with distinct str elements
        List<String> strlist = Arrays.asList("prem", "chand", "prem", "ooos", "ooos", "dopps", "ooos");
        List<String> distinctstrElement = strlist.stream().distinct().toList();
        System.out.println("Distinct str Element from ArrayList  ------ " + distinctstrElement);

        // Array with distinct elements
        int[] arr = {1, 1, 2, 3, 3, 3, 4, 5, 6, 6, 6, 7, 8};
        List<Integer> distinctElement1 = Arrays.stream(arr).boxed().distinct().toList();
        System.out.println("Distinct Element from Array  ------ " + distinctElement1);

    }
}

