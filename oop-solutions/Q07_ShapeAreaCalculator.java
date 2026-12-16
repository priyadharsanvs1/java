import java.util.List;

/**
 * Q7. Shape Area Calculator
 * Demonstrates polymorphism using an abstract base Shape class and concrete subclasses.
 *
 * DESIGN REFLECTION (in comments): Should Shape itself ever be created with no meaningful data?
 * -> No. Shape is an abstract concept—a generic "Shape" with no dimensions has no
 *    well-defined geometry or area. Making Shape `abstract` with an abstract `area()`
 *    method and a protected constructor requiring a valid name prevents callers from
 *    instantiating meaningless bare Shape objects while still enabling a single
 *    polymorphic List<Shape> collection.
 */
public class Q07_ShapeAreaCalculator {

    static abstract class Shape {
        private final String name;

        protected Shape(String name) {
            if (name == null || name.isBlank()) {
                throw new IllegalArgumentException("Shape must have a meaningful name");
            }
            this.name = name;
        }

        public String getName() {
            return name;
        }

        public abstract double area();
    }

    static class Circle extends Shape {
        private final double radius;

        public Circle(double radius) {
            super("Circle (r=" + radius + ")");
            if (radius <= 0) {
                throw new IllegalArgumentException("Radius must be positive");
            }
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    }

    static class Rectangle extends Shape {
        private final double width;
        private final double height;

        public Rectangle(double width, double height) {
            super("Rectangle (" + width + "x" + height + ")");
            if (width <= 0 || height <= 0) {
                throw new IllegalArgumentException("Dimensions must be positive");
            }
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width * height;
        }
    }

    static class Triangle extends Shape {
        private final double base;
        private final double height;

        public Triangle(double base, double height) {
            super("Triangle (b=" + base + ", h=" + height + ")");
            if (base <= 0 || height <= 0) {
                throw new IllegalArgumentException("Base and height must be positive");
            }
            this.base = base;
            this.height = height;
        }

        @Override
        public double area() {
            return 0.5 * base * height;
        }
    }

    public static void main(String[] args) {
        List<Shape> shapes = List.of(
                new Circle(5.0),         // ~78.54
                new Rectangle(8.0, 6.0), // 48.00
                new Triangle(10.0, 7.0)  // 35.00
        );

        Shape largest = null;
        System.out.println("=== Shape Areas (Polymorphic Dispatch, No Type Checks) ===");
        for (Shape shape : shapes) {
            double currentArea = shape.area();
            System.out.printf("%-28s -> Area: %.2f%n", shape.getName(), currentArea);
            if (largest == null || currentArea > largest.area()) {
                largest = shape;
            }
        }

        if (largest != null) {
            System.out.printf("%nLargest Shape: %s with Area %.2f%n",
                    largest.getName(), largest.area());
        }

        assert largest instanceof Circle;
    }
}
