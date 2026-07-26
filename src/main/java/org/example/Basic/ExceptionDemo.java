package org.example.Basic;

public class ExceptionDemo {
    public static void main(String[] args) {
        ExceptionDemo t= new ExceptionDemo();
        System.out.println(t.abc());
    }
    public int abc() {
        try {
            int i = 10 / 0;

        } catch (ArithmeticException e) {
            e.printStackTrace();
            System.exit(0);
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            try {
                int[] numbers = {10, 20, 30};
                int val= numbers[3];
                return 2;
            } catch (ArrayIndexOutOfBoundsException e) {
                e.printStackTrace();
            }
        }
        return 0;
    }
    }