package org.example.Java8StreamLogical;

import java.io.IOException;

public class StreamPractice {
    public static void main(String[] args) throws ArithmeticException {
        try{
            /*List<String> mutableList = new ArrayList<>();
            mutableList.add("A");
            mutableList.add("B");
            mutableList.add(null);
            List<String> immutableList = List.copyOf(mutableList); // ✅ Immutable copy
            mutableList.add("C"); // ✅ Allowed, doesn't affect `immutableList`
            System.out.println(mutableList);
            List<String> modifiableList = new ArrayList<>();
            modifiableList.add("A");
            List<String> unmodifiable = Collections.unmodifiableList(modifiableList);
            modifiableList.add("B"); // ❌ Throws UnsupportedOperationException
            System.out.println(modifiableList);*/
           // List<String> listNames = List.of("kuna", "runa", "kuna", "kanha");

//        Iterator<String> iterator = listNames.iterator();
//        while (iterator.hasNext()) {
//            System.out.println(iterator.next());
//        }
            /*Spliterator<String> spliterator = listNames.stream().sorted().spliterator();
            spliterator.forEachRemaining(System.out::println);*/

        }catch (Exception e){
        e.printStackTrace();}
    }
}





