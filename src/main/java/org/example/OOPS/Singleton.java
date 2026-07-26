package org.example.OOPS;

public class Singleton {
    public static void main(String[] args) {
        System.out.println(LazySingleton.getInstance());
        System.out.println(LazySingleton.getInstance());
        LazySingleton1 l=new LazySingleton1();
        System.out.println(l);
        LazySingleton1 l1=new LazySingleton1();
        System.out.println(l1);
    }
}
class LazySingleton {
    private static LazySingleton instance = null;
    // private constructor
    private LazySingleton() {
    }
    public static LazySingleton getInstance() {
        if (instance == null) {
            synchronized(LazySingleton.class) {
                // Double check
                if (instance == null) {
                    instance = new LazySingleton();
                }
            }
        }
        return instance;
    }
}
class LazySingleton1 {
    public LazySingleton1 instance1 = null;
    LazySingleton1(){
    }
    public LazySingleton1 getInstance() {
        instance1= new LazySingleton1();
        return instance1;
    }
}