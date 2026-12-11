import java.util.Arrays;

class Printer {
    void print(int x) {
        System.out.println("print(int): " + x);
    }

    void print(long x) {
        System.out.println("print(long): " + x);
    }

    void print(double x) {
        System.out.println("print(double): " + x);
    }

    void print(char x) {
        System.out.println("print(char): " + x);
    }

    void print(String x) {
        System.out.println("print(String): " + x);
    }

    void print(int[] x) {
        System.out.println("print(int[]): " + Arrays.toString(x));
    }

    void print(Object x) {
        System.out.println("print(Object): " + x);
    }

    void print(String... x) {
        System.out.println("print(String...): " + Arrays.toString(x));
    }
}

public class Q12_PrinterUtility {
    public static void main(String[] args) {
        Printer p = new Printer();

        // 1. Primitive widening: short and byte widen to the nearest wider type (int).
        // float widens to double since there is no print(float).
        short s = 12;
        byte b = 7;
        float f = 3.5f;
        p.print(s);
        p.print(b);
        p.print(f);

        // 2. Wrapper objects: Integer and Character both inherit from Object.
        // Java resolves non-boxing overloads (phase 1) before unboxing (phase 2),
        // so both hit print(Object) instead of unboxing to int or char.
        Integer boxedInt = 42;
        Character boxedChar = 'Z';
        p.print(boxedInt);
        p.print(boxedChar);

        // 3. null literal: calling p.print(null) directly will not compile because
        // print(String) and print(int[]) are both equally specific subtypes of Object.
        // Casting resolves the ambiguity:
        p.print((String) null);
        p.print((int[]) null);
        p.print((Object) null);

        // 4. Varargs vs array:
        // print("a", "b") packs the two Strings into an array and calls print(String...).
        // print(new String[]{"a", "b"}) passes an existing String[], which matches the
        // underlying String[] type of print(String...) directly and is more specific than
        // print(Object), so it also calls print(String...).
        p.print("a", "b");
        p.print(new String[] { "a", "b" });
    }
}
