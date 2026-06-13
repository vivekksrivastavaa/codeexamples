package org.example;

public class DefaultMethodExample {

    // Interface with default method
    interface Vehicle {
        void drive();

        // Default method
        default void stop() {
            System.out.println("Vehicle is stopping...");
        }

        // Another default method
        default void refuel() {
            System.out.println("Vehicle is refueling...");
        }
    }

    // Implementation class
    static class Car implements Vehicle {
        @Override
        public void drive() {
            System.out.println("Car is driving...");
        }

        // Can override default method if needed
        @Override
        public void stop() {
            System.out.println("Car stopped with brakes!");
        }
    }

    static class Bike implements Vehicle {
        @Override
        public void drive() {
            System.out.println("Bike is riding...");
        }

        // Using the default stop() method from interface
    }

    public static void main(String[] args) {
        System.out.println("=== Java 8 Default Methods ===\n");

        // Car object
        Vehicle car = new Car();
        car.drive();
        car.stop();
        car.refuel();

        System.out.println();

        // Bike object
        Vehicle bike = new Bike();
        bike.drive();
        bike.stop();  // Uses default method from interface
        bike.refuel(); // Uses default method from interface
    }
}
