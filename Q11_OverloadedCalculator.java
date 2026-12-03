class Calculator {
    int add(int a, int b) {
        System.out.println("called add(int, int)");
        return a + b;
    }

    double add(double a, double b) {
        System.out.println("called add(double, double)");
        return a + b;
    }

    double add(int a, double b) {
        System.out.println("called add(int, double)");
        return a + b;
    }

    int add(int a, int b, int c) {
        System.out.println("called add(int, int, int)");
        return a + b + c;
    }

    int add(int... nums) {
        System.out.println("called add(int...) with " + nums.length + " args");
        int sum = 0;
        for (int n : nums) {
            sum += n;
        }
        return sum;
    }

    double area(double radius) {
        System.out.println("called area(circle)");
        return Math.PI * radius * radius;
    }

    double area(double length, double width) {
        System.out.println("called area(rectangle)");
        return length * width;
    }

    double area(double base, double height, boolean isTriangle) {
        System.out.println("called area(triangle)");
        return isTriangle ? 0.5 * base * height : base * height;
    }
}

public class Q11_OverloadedCalculator {
    public static void main(String[] args) {
        Calculator calc = new Calculator();

        System.out.println("Result: " + calc.add(3, 4));
        System.out.println("Result: " + calc.add(2.5, 4.5));
        System.out.println("Result: " + calc.add(3, 4.5));
        System.out.println("Result: " + calc.add(1, 2, 3));
        System.out.println("Result: " + calc.add(1, 2, 3, 4, 5));

        // 5 is int, 10L is long. long cannot widen to int, so add(int,int) isn't eligible.
        // Both add(int, double) and add(double, double) apply, and add(int, double) wins as more specific.
        System.out.println("add(5, 10L) = " + calc.add(5, 10L));

        // 'a' (char) widens to int (97), so add(int, int) is chosen cleanly over varargs/double.
        System.out.println("add('a', 1) = " + calc.add('a', 1));

        // No arguments: only the varargs overload add(int...) matches.
        System.out.println("add()       = " + calc.add());

        System.out.println("\nAreas:");
        System.out.printf("Circle(5):          %.2f%n", calc.area(5.0));
        System.out.printf("Rectangle(4, 6):    %.2f%n", calc.area(4.0, 6.0));
        System.out.printf("Triangle(4, 6):     %.2f%n", calc.area(4.0, 6.0, true));
    }
}
