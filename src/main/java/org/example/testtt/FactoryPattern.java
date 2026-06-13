package org.example.testtt;

interface Shape {

    void draw();

}

class Circle implements Shape {

    public void draw() { System.out.println("Drawing Circle"); }

}

class Rectangle implements Shape {

    public void draw() { System.out.println("Drawing Rectangle"); }

}

class ShapeFactory {

    public Shape getShape(String shapeType) {

        if(shapeType.equalsIgnoreCase("CIRCLE")) return new Circle();

        if(shapeType.equalsIgnoreCase("RECTANGLE")) return new Rectangle();

        return null;

    }

}

public class FactoryPattern {

    public static void main(String[] args) {

        ShapeFactory factory = new ShapeFactory();

        Shape shape1 = factory.getShape("CIRCLE");

        shape1.draw();

    }

}
