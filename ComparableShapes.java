import java.util.Arrays;

// Common interface for all shapes
interface Shape extends Comparable<Shape> {
    double area();
    String getName();

    // Compare shapes based on their area
    @Override
    default int compareTo(Shape other) {
        return Double.compare(this.area(), other.area());
    }
}

class Circle implements Shape {
    private final double radius;

    Circle(double radius) {
        this.radius = radius;
    }

    public double area() {
        return Math.PI * radius * radius;
    }

    public String getName() {
        return "Circle";
    }
}

class Rectangle implements Shape {
    private final double length;
    private final double width;

    Rectangle(double length, double width) {
        this.length = length;
        this.width = width;
    }

    public double area() {
        return length * width;
    }

    public String getName() {
        return "Rectangle";
    }
}

class Triangle implements Shape {
    private final double base;
    private final double height;

    Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    public double area() {
        return 0.5 * base * height;
    }

    public String getName() {
        return "Triangle";
    }
}

public class ComparableShapes {
    public static void main(String[] args) {
        // Array containing different types of shapes
        Shape[] shapes = {
            new Circle(3),
            new Rectangle(4, 5),
            new Triangle(6, 4),
            new Circle(2),
            new Rectangle(3, 2)
        };

        System.out.println("SHAPES BEFORE SORTING");
        displayShapes(shapes);

        // Sort from smallest area to largest area
        Arrays.sort(shapes);

        System.out.println("\nSHAPES AFTER SORTING (SMALLEST TO LARGEST)");
        displayShapes(shapes);
    }

    private static void displayShapes(Shape[] shapes) {
        for (Shape shape : shapes) {
            System.out.printf("%-12s Area = %.2f%n",
                    shape.getName(), shape.area());
        }
    }
}
