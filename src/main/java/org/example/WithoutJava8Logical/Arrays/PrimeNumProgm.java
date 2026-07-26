package org.example.WithoutJava8Logical.Arrays;

public class PrimeNumProgm {
    static public void main(String[] args) {
        int num = 17;
        boolean flag = true;
        for (int i = 2; i<num /2; i++)

        {
            if (num % i == 0) {
                flag = false;
                break;
            }
        }
        if (flag) {
            System.out.println("Number is prime");
        } else
            System.out.println("Number is not prime");

    }
}

