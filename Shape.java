package com;

interface Shape {
    double area();
    double perimeter();
}

class Circle implements Shape {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return 3.14 * radius * radius;
    }

    public double perimeter() {
        return 2 * 3.14 * radius;
    }
}

class Square implements Shape {
    double side;

    Square(double side) {
        this.side = side;
    }

    public double area() {
        return side * side;
    }

    public double perimeter() {
        return 4 * side;
    }
}

abstract class Polygon {
    abstract int numberOfSides();
}

class Triangle extends Polygon {
    int numberOfSides() {
        return 3;
    }
}

class Rectangle extends Polygon {
    int numberOfSides() {
        return 4;
    }
}

public class ShapeDemo {
    public static void main(String[] args) {

        Shape c = new Circle(5);
        Shape s = new Square(4);

        System.out.println("Circle Area = " + c.area());
        System.out.println("Circle Perimeter = " + c.perimeter());

        System.out.println("Square Area = " + s.area());
        System.out.println("Square Perimeter = " + s.perimeter());

        Polygon t = new Triangle();
        Polygon r = new Rectangle();

        System.out.println("Triangle Sides = " + t.numberOfSides());
        System.out.println("Rectangle Sides = " + r.numberOfSides());
    }
}