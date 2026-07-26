package org.example.WithoutJava8String;

public class ReverseString {
    public static void main(String[] args) {
        System.out.println("Hello");
        String str = "Arun patidar.pune";
        String reverse = "";
        StringBuilder sb = new StringBuilder(str);
        System.out.println(sb.reverse());
        sb.append(str);
        System.out.println("Reverse String using StringBuilder");
        System.out.println(sb.reverse());
       //Reverse String without StringBuilder
        for (int i = 0; i<str.length(); i++) {
            reverse = str.charAt(i) + reverse;
        }
        // for(int i=str.length()-1;i>=0;i--) {
        // reverse=reverse+str.charAt(i);
        // }
        System.out.println("Reveres without method----" + reverse);
    }
}
