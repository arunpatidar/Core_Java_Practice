package org.example.Java8StreamLogical;

import java.util.Arrays;
import java.util.Comparator;

public class NthSmallestHighestNumber {
    public static void main(String[] args) {

        //Find the kth smallest element in an array using Java streams:
        int[] array = {4, 2, 7, 1, 5, 3, 9, 3, 6, 6};
        System.out.println("array index value ---- "+ array[3]);
        System.out.println("array length ------ "+ array.length);
        int k = 3; // Find the 3rd smallest element
        //1234567 skip (3-1) =2 -> 34567 ->findFirst = 3

        int kthSmallest = Arrays.stream(array).boxed().sorted().skip(k - 1).findFirst().orElse(-1);
        System.out.println("k th Smallest ---- "+ kthSmallest);

        int kthHighest = Arrays.stream(array).boxed().sorted(Comparator.reverseOrder()).skip(k - 1).findFirst().orElse(-1);
        System.out.println("k th Highest ---- "+ kthHighest);

    }
}
