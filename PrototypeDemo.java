/*
Q4. Implement the Prototype Pattern for deep cloning objects.

👉 Description:
   The Prototype pattern creates new objects by cloning existing ones.
   Each Shape implements a clone() method that returns a deep copy.
*/

interface Shape extends Cloneable {
    Shape clone();
}

class Circle implements Shape {
    int radius;
    public Circle(int r) { this.radius = r; }
    public Shape clone() { return new Circle(this.radius); }
    public String toString() { return "Circle with radius " + radius; }
}

class Rectangle implements Shape {
    int width, height;
    public Rectangle(int w, int h) { this.width = w; this.height = h; }
    public Shape clone() { return new Rectangle(this.width, this.height); }
    public String toString() { return "Rectangle " + width + "x" + height; }
}

public class PrototypeDemo {
    public static void main(String[] args) {
        Circle c1 = new Circle(5);
        Circle c2 = (Circle) c1.clone();
        System.out.println(c1);
        System.out.println(c2);
    }
}
