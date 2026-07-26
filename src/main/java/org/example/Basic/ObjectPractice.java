package org.example.Basic;

import java.io.IOException;
import java.util.*;

public class ObjectPractice {
    public static void main(String[] args) throws IOException {

        Set<Person> people = new HashSet<>();
        Person p = new Person("abc");
        System.out.println("String re-presentaion " + p);
        System.out.println("get class name "+ p.getClass());
        Person p1 = new Person("Alice");
        Person p2 = new Person("Alice");
        System.out.println(p1 == p2); // Output: false
        System.out.println(p1.name.equals(p2.name)); // Output: true
        people.add(new Person("Alice"));
        System.out.println(people.contains(new Person("Alice")));
        Object ob=new Object();
    }
}
class Person {
    String name;

    Person(String name) {
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Person person = (Person) obj;
        return Objects.equals(name, person.name);
    }
    @Override
    public int hashCode() {
        return Objects.hash(name);
    }
    @Override
    public String toString(){
        return "Person {name = "+ name +"}";
    }
}
