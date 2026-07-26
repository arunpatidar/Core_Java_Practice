package org.example.WithoutJava8Logical.Arrays;

public class ReversArray {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 9, 0, 4, 6};
        System.out.println(arr.length/2);
        for (int i = 0; i < arr.length / 2; i++) {
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }
        for(int k=0;k<arr.length;k++){
            System.out.print(arr[k] + " ");
       }
    }
}
