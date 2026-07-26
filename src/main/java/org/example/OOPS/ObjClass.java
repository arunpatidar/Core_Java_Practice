package org.example.OOPS;

public class ObjClass {
    public static void main(String[] args) {
        // Creating objects of Car class
        Car car1 = new Car("Tesla", 250);
        Car car2 = new Car("BMW", 220);

        // Calling method
        car1.display();
        car2.display();
    }
}
class Car {
    String brand;
    int speed;

    // Constructor
    Car(String brand, int speed) {
        this.brand = brand;
        this.speed = speed;
    }

    // Method to display car details
    void display() {
        System.out.println("Car Brand: " + brand + ", Speed: " + speed + " km/h");
    }
}
