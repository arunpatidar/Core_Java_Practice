package org.example.WithoutJava8Logical.Arrays;

public class MatchElementArray {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 9, 5, 0, 4, 2};
        for (int i = 0; i < arr.length; i++) {
            for (int j = i+1; j < arr.length; j++) {
                if (arr[i] == arr[j]) {
                    System.out.print(arr[i]);
                }
            }
        }
    }
}
