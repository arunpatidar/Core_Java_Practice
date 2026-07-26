package org.example.Java8StreamLogical;

import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class StreamLazyDemo {
    public StreamLazyDemo() throws ClassNotFoundException, InvocationTargetException, InstantiationException, IllegalAccessException, NoSuchMethodException {
    }

    public static void main(String[] args) throws ClassNotFoundException, InstantiationException, IllegalAccessException, NoSuchMethodException, InvocationTargetException {
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);

        list.stream()
                .filter(x -> {
                    System.out.println("Filtering: " + x);
                    return x % 2 == 0;
                }).forEach(System.out::println);

        System.out.println("Done");
        Class.forName("StreamLazyDemo")/*.getDeclaredConstructor()*/.newInstance();
    }

}


