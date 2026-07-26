package org.example.CollectionProg;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class RemoveDuplicateElementUsingHashSet {
    public static void main(String[] args) {
        ArrayList<Integer>numbersList = new ArrayList<>(Arrays.asList(1, 1, 2, 34,5,5,3,16,7,90,3, 3, 3,9,23,3,5,6,95,34,22, 4, 5, 6, 6, 6, 7, 8));

        System.out.println(numbersList);

        Set<Integer>hashSet = new HashSet<>(numbersList);
        Set<Integer>linkedHashSet = new LinkedHashSet<>(numbersList);
        ArrayList<Integer>listWithoutDuplicates = new ArrayList<>(hashSet);

        System.out.println("List---"+listWithoutDuplicates);
        System.out.println("HashSet---"+hashSet);
        System.out.println("linkedHashSet---"+linkedHashSet);
    }
}

