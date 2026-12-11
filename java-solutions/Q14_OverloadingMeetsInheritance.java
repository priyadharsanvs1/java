class Shape {
    String label() {
        return "generic shape";
    }

    String renderDynamic() {
        return "Drawing generic Shape";
    }
}

class Circle extends Shape {
    @Override
    String label() {
        return "Circle";
    }

    @Override
    String renderDynamic() {
        return "Drawing Circle (radius-based)";
    }
}

class Square extends Shape {
    @Override
    String label() {
        return "Square";
    }

    @Override
    String renderDynamic() {
        return "Drawing Square (4 equal sides)";
    }
}

class Renderer {
    // Broken design: overload resolution uses compile-time parameter types, not runtime type.
    String draw(Shape s) {
        return "Renderer.draw(Shape) -> " + s.label();
    }

    String draw(Circle c) {
        return "Renderer.draw(Circle) -> " + c.label();
    }

    String draw(Square s) {
        return "Renderer.draw(Square) -> " + s.label();
    }

    // Fixed design: single polymorphic entry point delegating to overridden method.
    String drawFixed(Shape s) {
        return s.renderDynamic();
    }
}

public class Q14_OverloadingMeetsInheritance {
    public static void main(String[] args) {
        Renderer renderer = new Renderer();

        Shape s1 = new Shape();
        Shape s2 = new Circle();
        Shape s3 = new Square();
        Shape[] shapes = { s1, s2, s3 };

        System.out.printf("%-39s | %-34s%n", "BROKEN (Overloading / Static)", "FIXED (Overriding / Dynamic)");
        System.out.println("-".repeat(76));

        for (Shape s : shapes) {
            String broken = renderer.draw(s);
            String fixed = renderer.drawFixed(s);
            System.out.printf("%-39s | %-34s%n", broken, fixed);
        }

        // Direct Circle/Square references do hit the specific overloads, showing it depends on
        // declared variable type at compile time rather than the object created with `new`.
        Circle actualCircle = new Circle();
        Square actualSquare = new Square();
        System.out.println("\nWith exact compile-time types:");
        System.out.printf("%-39s | %-34s%n", renderer.draw(actualCircle), renderer.drawFixed(actualCircle));
        System.out.printf("%-39s | %-34s%n", renderer.draw(actualSquare), renderer.drawFixed(actualSquare));
    }
}
