package org.example.Java17;

public class Java9TO21Methods {
    public static void main(String[] args) {
        // This is isBalank()
       // String s= "\n6767";
       // System.out.println(s.isBlank());
       // System.out.println(s.isEmpty());

        // This is line()
       // String str = "I\nam\nthe\ncreator of this Blog";
       // System.out.println(str.lines().collect(Collectors.toList()));

        // This is trip()
        String s1= "\u6767";
        System.out.println(s1.trim());
        System.out.println(s1.strip());

        //This is repeat()
        //System.out.println("arun ".repeat(10));
        String s= "  hello arun  ";
        String s2= new String("Hi");
        StringBuilder sb= new StringBuilder("App");
        StringBuffer sbff= new StringBuffer("App");
        System.out.println(s.trim());
    }
}
