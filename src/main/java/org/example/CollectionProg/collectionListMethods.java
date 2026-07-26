package org.example.CollectionProg;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.stream.Collectors;

public class collectionListMethods {
    public static void main(String[] args) {
        //add
        List<String> list = new ArrayList<>();
        list.reversed();
        list.add("Apple");
        list.add("Banana");
        System.out.println(list); // Output: [Apple, Banana]
        list.reversed();
        System.out.println(list);
        //addAll
        List<String> list1 = new ArrayList<>();
        list1.add("Apple");
        List<String> list2 = new ArrayList<>();
        list2.add("Banana");
        list2.add("Cherry");
        list1.addAll(list2);
        System.out.println(list1); // Output: [Apple, Banana, Cherry]

        //remove
        List<String> list3 = new ArrayList<>();
        list3.add("Apple");
        list3.add("Banana");
        list3.remove("Apple");
        System.out.println(list3); // Output: [Banana]
        //removeAll
        List<String> list4 = new ArrayList<>();
        list4.add("Apple");
        list4.add("Banana");
        List<String> removeList = new ArrayList<>();
        removeList.add("Banana");
        list4.removeAll(removeList);
        System.out.println(list4); // Output: [Apple]
        //contain
        List<String> list5 = new ArrayList<>();
        list5.add("Apple");
        System.out.println(list5.contains("Apple")); // Output: true
        // containsAll
        List<String> list6 = new ArrayList<>();
        list6.add("Apple");
        list6.add("Banana");
        List<String> checkList = new ArrayList<>();
        checkList.add("Apple");
        System.out.println(list6.containsAll(checkList)); // Output: true
        //size
        List<String> list7 = new ArrayList<>();
        list7.add("Apple");
        System.out.println(list7.size()); // Output: 1
        //empty
        List<String> list8 = new ArrayList<>();
        System.out.println(list8.isEmpty()); // Output: true
        //Iterate
        List<String> list9 = new ArrayList<>();
        list9.add("Apple");
        list9.add("Banana");

        Iterator<String> iterator = list.iterator();
        while (iterator.hasNext()) {
            System.out.println(iterator.next());
            //Array
            List<String> list10 = new ArrayList<>();
            ArrayList a=new ArrayList();

            list10.add("Apple");
            list10.add("Banana");
            Object[] array = list10.toArray();
            for (Object obj : array) {
                System.out.println(obj);
                //clear
                List<String> list11 = new ArrayList<>();
                list11.add("Apple");
                list11.clear();
                System.out.println(list11.isEmpty()); // Output: true
                //Stream Operations (Java 8+)

                List<String> list12 = new ArrayList<>();
                list12.add("Apple");
                list12.add("Banana");
                list12.add("Cherry");

                List<String> filteredList = list12.stream()
                        .filter(s -> s.startsWith("B"))
                        .collect(Collectors.toList());
                System.out.println(filteredList); // Output: [Banana]

            }
        }
    }
    }