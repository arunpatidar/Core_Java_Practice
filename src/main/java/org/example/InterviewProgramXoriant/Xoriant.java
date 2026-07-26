package org.example.InterviewProgramXoriant;

import java.util.HashMap;
import java.util.Map;


public class Xoriant {
    public static void main(String[] args) {
        System.out.println("Hello Java");
        String str1 = "Listen";
        String str2 = "Silent";
        if(isAnagram (str1, str2)){
            System.out.println(str1 + "and" + str2 + "are anagrams");
        }else{
            System.out.println(str1 + "and" + str2 + "are not anagrams");
        }
    }

    public static boolean isAnagram(String str1, String str2){
        String s1 = str1.replaceAll("//s", "").toLowerCase();
        String s2 = str2.replaceAll("//s", "").toLowerCase();

        if(s1.length() != s2.length()){
            return false;
        }
        Map<Character, Integer> map = new HashMap();
        for(char c : s1.toCharArray()){
            map.put(c, map.getOrDefault(c, 0)+1);
        }
        for(char c : s2.toCharArray()){
            if(!map.containsKey(c)){
                return false;
            }
            map.put(c, map.get(c)-1);
            if(map.get(c)<0){
                return false;
            }
        }
        return true;
            }

}
