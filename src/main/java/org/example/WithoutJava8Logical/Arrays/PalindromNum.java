package org.example.WithoutJava8Logical.Arrays;

public class PalindromNum {
    public static void main(String[] args) {
        int num = 454;
        int sum = 0;
        int reminder;
        int temp = num;
        while (num> 0) {
            reminder = num % 10;
            sum = (reminder * 10) + sum;
            num = num / 10;
        }
        if (temp == sum) {
            System.out.println("Number is palindrome");
        } else
            System.out.println("Number is not palindrome");
    }
}

