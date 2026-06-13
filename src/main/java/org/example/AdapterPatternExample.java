package org.example;

// Simple Adapter Pattern example
// Target interface that the client expects
interface Shape {
    void draw();
}

// Adaptee: an existing class with an incompatible interface
class LegacyRectangle {
    public void drawRect() {
        System.out.println("LegacyRectangle: drawRect()");
    }
}

// Adapter: makes LegacyRectangle compatible with Shape
class RectangleAdapter implements Shape {
    private final LegacyRectangle legacyRectangle;

    public RectangleAdapter(LegacyRectangle legacyRectangle) {
        this.legacyRectangle = legacyRectangle;
    }

    @Override
    public void draw() {
        // translate the call from Shape to the adaptee's method
        legacyRectangle.drawRect();
    }
}

public class AdapterPatternExample {
    public static void main(String[] args) {
        System.out.println("=== Adapter Pattern Example ===");

        // Client code works with the Shape interface
        Shape rectangle = new RectangleAdapter(new LegacyRectangle());
        rectangle.draw();

        // If you had other shapes, they'd implement Shape directly
        System.out.println("Client code remains unchanged while using the adapter.");
    }
}

