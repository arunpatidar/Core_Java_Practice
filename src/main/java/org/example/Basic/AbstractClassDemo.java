package org.example.Basic;

abstract class TestDemo1 {
    TestDemo1() {
            System.out.println("Animal constructor called");
        }

        abstract void makeSound();
    }
   class TestDemo2 extends TestDemo1 {
       TestDemo2() {
           System.out.println("Dog constructor called");
       }

       @Override
       void makeSound() {
           System.out.println("Woof!");
       }
   }
   public class AbstractClassDemo {
        public static void main(String[] args) {
            TestDemo2 dog = new TestDemo2();
            dog.makeSound();
        }

}
