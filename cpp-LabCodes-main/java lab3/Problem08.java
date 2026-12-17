import java.util.Arrays;

abstract class Shape {
    abstract double area();
    abstract double perimeter();

    int compareArea(Shape other) {
        return Double.compare(this.area(), other.area());
    }

    int compareArea(double targetArea) {
        return Double.compare(this.area(), targetArea);
    }
}

class Circle extends Shape {
    double radius;

    Circle() {
        this.radius = 1.0;
    }

    Circle(double radius) {
        this.radius = radius;
    }

    @Override
    double area() {
        return Math.PI * radius * radius;
    }

    @Override
    double perimeter() {
        return 2 * Math.PI * radius;
    }
}

class Rectangle extends Shape {
    double length;
    double width;

    Rectangle(double side) {
        this.length = side;
        this.width = side;
    }

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    @Override
    double area() {
        return length * width;
    }

    @Override
    double perimeter() {
        return 2 * (length + width);
    }
}

class Triangle extends Shape {
    double a, b, c;

    Triangle(double side) {
        this.a = side;
        this.b = side;
        this.c = side;
    }

    Triangle(double a, double b, double c) {
        this.a = a;
        this.b = b;
        this.c = c;
    }

    @Override
    double area() {
        double s = perimeter() / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    @Override
    double perimeter() {
        return a + b + c;
    }
}

public class Problem08 {
    public static void main(String[] args) {
        Shape[] shapes = {
            new Circle(5.0),
            new Rectangle(4.0, 6.0),
            new Triangle(3.0, 4.0, 5.0),
            new Rectangle(10.0)
        };

        Arrays.sort(shapes, (s1, s2) -> s2.compareArea(s1));

        for (Shape s : shapes) {
            System.out.printf("%s -> Area: %.2f%n", s.getClass().getSimpleName(), s.area());
        }

        System.out.println("Comparison with 50.0: " + shapes[0].compareArea(50.0));
    }
}

