package org.example.WithoutJava8Logical.Arrays;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class RemoveDuplicateElement {
    public static void main(String[] args) {
        try {
            int arr[] = {10, 20, 30, 40, 50, 40, 20, 60, 70};
            Arrays.sort(arr);
            System.out.println(arr);
            int j = 0;
            int length = arr.length;
            for (int i = 0; i <= length; i++) {
                if (arr[i] != arr[i + 1]) {
                    arr[j++] = arr[i];
                }
            }
            arr[j++] = arr[length - 1];
            System.out.println(arr[j]);
        } catch (Exception e) {
            e.printStackTrace();
        }
        // ========= Using set =========
        /*Set<Integer> set = new HashSet<>();
        for (int num : arr) {
            set.add(num);
        }
        System.out.println("Array with duplicates removed: " + set);*/
    }
}

