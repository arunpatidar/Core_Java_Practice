package org.example.Java8StreamLogical;

public class StreamBasic {
    public static void main(String[] args) {
/*List<Integer> list1 = Arrays.asList(1, 3, 5, 7, 9);
        List<Integer> list2 = Arrays.asList(2, 4, 6, 8, 10);
        List<Integer>mergedList = Stream.concat(list1.stream(), list2.stream()).sorted().toList();
        System.out.println("mergedList------"+mergedList);*/

        /*List<String>mutablelist = Stream.of("Hello").collect(Collectors.toList());// mutable list
        System.out.println("list before ---"+mutablelist);
mutablelist.add("Hi this is mutable list");
        System.out.println("list after -----"+mutablelist);*/

        /*List<String>unmutablelist = Stream.of("Hello").toList(); //unmutale list
        System.out.println("list before ---"+unmutablelist);
unmutablelist.add("Hi this is unmutable list");
        System.out.println("list after -----"+unmutablelist);*/

        /*List<Integer>numbersWithDuplicates = Arrays.asList(1, 2, 3, 2, 4, 1, 5, 6, 5);
        List<Integer>uniqueNumbers = numbersWithDuplicates.stream().distinct().toList();
        System.out.println("uniqueNumbers-------"+uniqueNumbers);*/

    }

}
