interface Drawable {
    void draw();
}

abstract class Shape {
    abstract double calculateArea();

    void display() {
        System.out.println("Area: " + calculateArea());
    }
}

class Circle extends Shape implements Drawable {
    double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Circle with radius " + radius);
    }

    @Override
    double calculateArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape implements Drawable {
    double length;
    double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    public void draw() {
        System.out.println("Drawing a Rectangle of " + length + " x " + width);
    }

    @Override
    double calculateArea() {
        return length * width;
    }
}

public class Problem3 {
    public static void main(String[] args) {
        Circle c = new Circle(5.0);
        c.draw();
        c.display();

        Rectangle r = new Rectangle(4.0, 6.0);
        r.draw();
        r.display();
    }
}
