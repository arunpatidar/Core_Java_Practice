package org.example.WithoutJava8Logical.Arrays;

public class SortArrayAscDesOrder {
    public static void main(String[] args) {
        int [] array = {5, 2, 9, 1, 6};
        selectionSort(array);
        System.out.println("Sorted array:");
        for (int num : array) {
            System.out.print(num + " ");
        }
       //  Sorting the array in ascending order
        /*Arrays.sort(array);
        int n =5;
        if(array.length >= n)
        System.out.println("after sort Nth highest --- "+array[array.length-n]);
        else
            System.out.println("array len is out of bound");*/
    }
    public static void selectionSort(int[] array) {
        int n = array.length;
        for (int i = 0; i < n - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < n; j++) {
                if (array[minIndex] > array[j]) {
                    // array[minIndex] > array[j]  => Ascending order
                    // array[minIndex] < array[j]  => descending order
                    minIndex = j;
                }
            }
            // Swap array[i] and array[minIndex]
            int temp = array[i];
            array[i] = array[minIndex];
            array[minIndex] = temp;
        }
    }
}

