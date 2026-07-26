package org.example.CollectionProg;

import java.util.HashMap;
import java.util.Map;

public class HashMapDemo {
    public static void main(String[] args) {
        Map<Person, String> map = new HashMap<>();

        Person p1 = new Person("Alice", 30);
        Person p2 = new Person("Bob", 25);

        map.put(p1, "Engineer");
        map.put(p2, "Designer");

        // Lookup with same data as p1
        Person lookup = new Person("Alice", 30);

        System.out.println(map.get(lookup)); // Output: Engineer
    }
}
