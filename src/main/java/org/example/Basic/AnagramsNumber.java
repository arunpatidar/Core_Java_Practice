package org.example.Basic;

import java.util.function.Function;
import java.util.stream.Collectors;

public class AnagramsNumber {
    public static void main(String[] args) {

        //Anagram checker - Write a function to check if two strings are anagrams "Race" and "Care"
        String s1 = "race";
        String s2 =  "cara";
        s1 = s1.replaceAll("//s","");
        s2 = s2.replaceAll("//s","");
        if(s1.length() != s2.length()){
            System.out.println("Str is not anagrams");
        }
       var f1 = s1.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        var f2 = s2.chars().mapToObj(c -> (char) c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
    if(f1.equals(f2)) {
        System.out.println("Str is anagrams");
    }else
        System.out.println("Str is not anagrams");
    }
    }






