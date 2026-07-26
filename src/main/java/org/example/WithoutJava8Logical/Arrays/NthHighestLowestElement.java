package org.example.WithoutJava8Logical.Arrays;

public class NthHighestLowestElement {
    public static void main(String[] args) {
        int [] arry = {80,6,4,8,4,43,15,45,76,33,20,76,78,55};
        System.out.println("arry.length----"+arry.length);
        int kthMax= 5;
        int ktMin =2;
        for(int i=0;i<arry.length;i++){
            for(int j=i+1;j<arry.length;j++){
                if(arry[i]<arry[j]){
                    int temp=arry[i];
                    arry[i]=arry[j];
                    arry[j]=temp;
                    }
            }
            System.out.println(arry[i]);
        }
        //System.out.println("kth highest element : " +arry[arry.length-kthMax]); //(arry[i]>arry[j])
        System.out.println("kth lowest element : " +arry[arry.length-ktMin]); //(arry[i]<arry[j])
    }
}

/*
In your code, the condition i < array.length - 1 is used because you are performing a comparison between elements of the array, and accessing array[i + 1] in the inner loop.
If the outer loop ran until i < array.length, the inner loop (for(int j = i + 1; j < array.length; j++)) would attempt to access array[i + 1] when i is at the last index of the array, resulting in an ArrayIndexOutOfBoundsException.
        Explanation:
        1. Outer Loop (i):
The condition i < array.length - 1 ensures that i stops at the second-to-last element.
This is because the last element doesn't need to be compared with any element after it (there are none).
        2. Inner Loop (j):
The inner loop starts from j = i + 1, comparing the current element (array[i]) with the subsequent elements in the array.
        3. Why i < array.length - 1?
If i were allowed to reach array.length - 1 (the last index), the inner loop (j = i + 1) would result in j = array.length, which is an invalid index for the array.

Example:
Consider an array of length 5 (array.length = 5):
Indexes: 0, 1, 2, 3, 4.
With i < array.length - 1, the outer loop runs for:
i = 0, 1, 2, 3.
For each i, the inner loop starts from j = i + 1:
        For i = 3, j would run from 4 to 4.
If the condition were i < array.length, the outer loop would run for i = 4. The inner loop would then try to start at j = 5, causing an error.

Summary:
i < array.length - 1 is necessary to:
        1. Prevent ArrayIndexOutOfBoundsException when accessing array[j] in the inner loop.
        2. Optimize the loop to avoid unnecessary comparisons, as the last element has no further elements to compare.
*/
