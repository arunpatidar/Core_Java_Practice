package org.example.Java8StreamLogical;

import java.util.Optional;

public class Java8Optional {
    public static void main(String[] args) {
try {
    String[] str = {"A", "B", "C", "D", "E", null, "G", "H", "I", "J", "K",};
    Optional<String> s1 = Optional.of(str[5]);
    System.out.println("Check s1 is Empty:- " + s1.isEmpty()); // True
    System.out.println("Check s1 is Present:- " + s1.isPresent()); // False
    //Optional<String> s3 = Optional.of(str[5]); // NullPointerException
    //System.out.println("Check is Present:- " + s3); // False
}catch (Exception e){
e.printStackTrace();
}
        /*String name1 = "Rohan"; // Initializing variable
        Optional<String> name = Optional.ofNullable(name1);
        if(name.isPresent()) {
            System.out.println("In side if block");
            char ch = name1.charAt(0);
            System.out.println("ch value -------" + ch);  // No NullPointerException
        }else {
            System.out.println("Value is null");
        }*/

    }
}

