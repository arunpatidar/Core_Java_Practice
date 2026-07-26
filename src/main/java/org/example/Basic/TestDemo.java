package org.example.Basic;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;

public class TestDemo {
    public static void main(String[] args) {

        /*input  :-  john, amit, application
        output :-  amit, application, john
         output :-  amit, john, application*/

        /*List<String> str = Arrays.asList("john", "amit", "application");
        str.stream().sorted(Comparator.naturalOrder()).forEach(System.out:: println);
        System.out.println("--------------");
        str.stream().sorted(Comparator.comparing(String :: length).thenComparing(Comparator.naturalOrder())).forEach(System.out:: println);
*/

    }

}

class Employee{
    int id;
    String name;
    String department;

   /* @Override
    public boolean equals(Object o) {
        if (!(o instanceof Employee employee)) return false;
        return id == employee.id && Objects.equals(name, employee.name) && Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, department);
    }*/

    /*@Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return id == employee.id && Objects.equals(name, employee.name) && Objects.equals(department, employee.department);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, name, department);
    }*/
}

