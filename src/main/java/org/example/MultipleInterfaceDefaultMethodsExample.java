package org.example;

public class MultipleInterfaceDefaultMethodsExample {

    // First interface with default method
    interface Printable {
        default void print() {
            System.out.println("Printing from Printable interface...");
        }
    }

    // Second interface with default method
    interface Displayable {
        default void display() {
            System.out.println("Displaying from Displayable interface...");
        }
    }

    // Third interface with conflicting default method name
    interface Showable {
        default void print() {
            System.out.println("Printing from Showable interface...");
        }
    }

    // Implementation 1: No conflict (different method names)
    static class Document implements Printable, Displayable {
        @Override
        public void print() {
            System.out.println("Document is printing...");
        }

        @Override
        public void display() {
            System.out.println("Document is displaying...");
        }
    }

    // Implementation 2: Conflict resolution (same method name in multiple interfaces)
    static class DynamicContent implements Printable, Showable {
        @Override
        public void print() {
            // Must explicitly resolve conflict by overriding
            System.out.println("Resolving conflict - Custom print implementation");
            Printable.super.print();
            Showable.super.print();
        }
    }

    // Implementation 3: Using static methods from multiple interfaces
    interface Calculator1 {
        static void calculate() {
            System.out.println("Calculator1 static method");
        }
    }

    interface Calculator2 {
        static void calculate() {
            System.out.println("Calculator2 static method");
        }
    }

    static class MyCalculator implements Calculator1, Calculator2 {
        // No conflict with static methods - they don't inherit
        // Must call them with interface name
    }

    public static void main(String[] args) {
        System.out.println("=== Multiple Interface Default Methods ===\n");

        // Example 1: No conflict
        System.out.println("--- No Conflict Example ---");
        Document doc = new Document();
        doc.print();
        doc.display();

        System.out.println();

        // Example 2: Conflict resolution
        System.out.println("--- Conflict Resolution Example ---");
        DynamicContent content = new DynamicContent();
        content.print();

        System.out.println();

        // Example 3: Static methods (no inheritance, no conflict)
        System.out.println("--- Static Methods (No Conflict) ---");
        Calculator1.calculate();
        Calculator2.calculate();
        System.out.println("Each interface's static method called individually");
    }
}
