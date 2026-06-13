package org.example;

public class FactoryPatternExample {

    // Product interface
    interface Shape {
        void draw();
    }

    // Concrete products
    static class Circle implements Shape {
        @Override
        public void draw() {
            System.out.println("Drawing Circle");
        }
    }

    static class Rectangle implements Shape {
        @Override
        public void draw() {
            System.out.println("Drawing Rectangle");
        }
    }

    static class Triangle implements Shape {
        @Override
        public void draw() {
            System.out.println("Drawing Triangle");
        }
    }

    // Factory class
    static class ShapeFactory {
        public static Shape createShape(String shapeType) {
            if (shapeType == null || shapeType.isEmpty()) {
                return null;
            }

            if (shapeType.equalsIgnoreCase("CIRCLE")) {
                return new Circle();
            } else if (shapeType.equalsIgnoreCase("RECTANGLE")) {
                return new Rectangle();
            } else if (shapeType.equalsIgnoreCase("TRIANGLE")) {
                return new Triangle();
            }
            return null;
        }
    }

    public static void main(String[] args) {
        System.out.println("=== Factory Pattern Example ===\n");

        // Using factory to create objects
        Shape circle = ShapeFactory.createShape("CIRCLE");
        circle.draw();

        Shape rectangle = ShapeFactory.createShape("RECTANGLE");
        rectangle.draw();

        Shape triangle = ShapeFactory.createShape("TRIANGLE");
        triangle.draw();
    }
}
