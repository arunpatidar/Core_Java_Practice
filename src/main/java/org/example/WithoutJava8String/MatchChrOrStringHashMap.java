package org.example.WithoutJava8String;

import java.util.HashMap;
import java.util.Set;

public class MatchChrOrStringHashMap {
    public static void main(String[] args) {
        System.out.println("Hello");
        // =========== match Char ==============
        String str = "capgemini";
        HashMap<Character, Integer> hm = new HashMap<>();
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (hm.containsKey(ch)) {
                int count = hm.get(ch);
                hm.put(ch, count + 1);
            } else {
                hm.put(ch, 1);
            }
            Set<Character> st = hm.keySet();
            for (Character s : st) {
                int c = hm.get(s);
                if (c > 1) {
                    System.out.println("Match Char with count " +ch+ "---" + c);
                }
            }
        }
        //=====================================================

        //=========== match String ===================
        String string = "Hi i am arun kumar am patidar";
        String[] charArray = string.split(" ");
        HashMap<String, Integer> hashMap = new HashMap<>();
        for (int i = 0; i < charArray.length; i++) {
            if (hashMap.containsKey(charArray[i])) {
                int count = hashMap.get(charArray[i]);
                hashMap.put(charArray[i], count + 1);
            } else {
                hashMap.put(charArray[i], 1);
            }
        }
        System.out.println("Match String with count");
        System.out.println(hashMap);

    }
}