class SafeMath {
    static int add(int a, int b) {
        long sum = (long) a + b;
        if (sum > Integer.MAX_VALUE || sum < Integer.MIN_VALUE) {
            throw new ArithmeticException("int overflow on add(" + a + ", " + b + ")");
        }
        return (int) sum;
    }

    static int multiply(int a, int b) {
        long prod = (long) a * b;
        if (prod > Integer.MAX_VALUE || prod < Integer.MIN_VALUE) {
            throw new ArithmeticException("int overflow on multiply(" + a + ", " + b + ")");
        }
        return (int) prod;
    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException("byte truncation on toByte(" + value + ")");
        }
        return (byte) value;
    }
}

public class Q03_OverflowDetector {
    public static void main(String[] args) {
        System.out.println("Safe add(40, 25) = " + SafeMath.add(40, 25));
        System.out.println("Safe multiply(250, 40) = " + SafeMath.multiply(250, 40));
        System.out.println("Safe toByte(120) = " + SafeMath.toByte(120));

        try {
            System.out.println(SafeMath.add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            System.out.println(SafeMath.multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        try {
            System.out.println(SafeMath.toByte(200));
        } catch (ArithmeticException e) {
            System.out.println("Caught: " + e.getMessage());
        }
    }
}
