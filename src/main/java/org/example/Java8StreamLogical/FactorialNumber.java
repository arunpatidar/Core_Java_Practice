package org.example.Java8StreamLogical;

import java.util.stream.LongStream;

public class FactorialNumber {
    public static void main(String[] args) {
        int fact = 1, number = 9;
        for (int i = 1; i <= number; i++) {
            fact = fact * i;
        }
        int val= FactorialNumber.factorial(number);
        System.out.println("using recursion function factorial of " + number + " is :-" + val);
        System.out.println("using for loop factorial of " + number + " is :-" + fact);

        // factorialUsingStreams
        Long value = LongStream.rangeClosed(1, number)
                .reduce(1, (long x, long y) -> x * y);
        System.out.println("using stream factorial of " + number + " is :-" + value);
    }
        //Using recursion function
        static int factorial (int number){
            if(number==0)
                return 1;
            else
                return (number*factorial(number-1));
        }
    }