package org.example.OOPS;

import java.util.*;
import java.util.Collections;
import java.util.Map;
import java.util.stream.Collectors;

import static java.util.List.of;
import static java.util.stream.Collectors.collectingAndThen;
import static java.util.stream.Collectors.partitioningBy;

class Demo {
    public static void main(String[] args) {
        {
            List<Integer> numList = Arrays.asList(1,2,3,4,2,6,8,5,4,34);
            int num = numList.stream().max(Comparator.naturalOrder()).get();
            System.out.println(num);
        }
    }
    }
