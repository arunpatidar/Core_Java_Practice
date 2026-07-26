package org.example.Basic;

public class SwitchCaseDemo {
        public static void main(String[] args) {
            System.out.println("Try programiz.pro");
            String day ="abc";
            String dayValues = dayValues (day);
            System.out.println(dayValues);
        }
    public static String dayValues ( String day) {
        return  switch (day) {
            case "Monday","Tuesday","Wednesday","Thursday","Friday"
                    -> "Week day";
            case "Saturday", "Sunday" -> "Weekend";
            default->"Unknown";
        };
    }
}

