public class Q05_TypePromotionLab {

    static String typeOf(byte v) { return "byte"; }
    static String typeOf(short v) { return "short"; }
    static String typeOf(char v) { return "char"; }
    static String typeOf(int v) { return "int"; }
    static String typeOf(long v) { return "long"; }
    static String typeOf(float v) { return "float"; }
    static String typeOf(double v) { return "double"; }

    public static void main(String[] args) {
        byte b1 = 10;
        byte b2 = 20;
        System.out.println("byte + byte: " + (b1 + b2) + " -> type: " + typeOf(b1 + b2));

        char ch = 'A';
        int offset = 5;
        System.out.println("char + int:  " + (ch + offset) + " -> type: " + typeOf(ch + offset));

        int x = 7;
        x *= 2.5; // equivalent to (int) (x * 2.5), so 17.5 gets truncated to 17
        System.out.println("x *= 2.5 (from 7): " + x + " -> type: " + typeOf(x));

        int intDiv = 7 / 2;
        double floatDiv = 7 / 2.0;
        System.out.println("int division (7 / 2):     " + intDiv + " -> type: " + typeOf(7 / 2));
        System.out.println("float division (7 / 2.0): " + floatDiv + " -> type: " + typeOf(7 / 2.0));

        int bigInt = 16777217; // 2^24 + 1, cannot be represented exactly in 24-bit float mantissa
        float asFloat = bigInt;
        System.out.println("original int: " + bigInt + " (" + typeOf(bigInt) + ")");
        System.out.printf("as float:     %.1f (%s) -> lost %d%n",
                asFloat, typeOf(asFloat), (bigInt - (int) asFloat));
    }
}
