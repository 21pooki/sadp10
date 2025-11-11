/*
Q2. Refactor a shape area calculation logic to adhere to OCP.
   - Create abstract class Shape and concrete classes for Circle, Square, and Triangle.
   - Each shape should implement its own area() method.

👉 Description:
   The Open/Closed Principle states that classes should be open for extension but closed for modification.
   Here, new shapes can be added without changing existing code.
*/

abstract class Shape {
    public abstract double area();
}

class Circle extends Shape {
    private final double radius;
    public Circle(double radius) { this.radius = radius; }
    public double area() { return Math.PI * radius * radius; }
}

class Square extends Shape {
    private final double side;
    public Square(double side) { this.side = side; }
    public double area() { return side * side; }
}

class Triangle extends Shape {
    private final double base, height;
    public Triangle(double base, double height) { this.base = base; this.height = height; }
    public double area() { return 0.5 * base * height; }
}

public class OCPDemo {
    public static void main(String[] args) {
        Shape[] shapes = { new Circle(2), new Square(3), new Triangle(4, 5) };
        for (Shape s : shapes) {
            System.out.println(s.getClass().getSimpleName() + " area = " + s.area());
        }
    }
}
