public class Q04_NumberSwapAndBitTricks {

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;
        while (n != 0) {
            n &= (n - 1);
            count++;
        }
        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    static String to32BitBinary(int n) {
        char[] bits = new char[32];
        for (int i = 31; i >= 0; i--) {
            bits[31 - i] = ((n >>> i) & 1) == 1 ? '1' : '0';
        }
        return new String(bits);
    }

    public static void main(String[] args) {
        int[] xs = { 8, 13, 0, -16, 64, -7 };
        int[] ys = { 21, 9, 42, 5, 64, 3 };

        System.out.println("--- XOR Swap ---");
        for (int i = 0; i < xs.length; i++) {
            int a = xs[i];
            int b = ys[i];
            a = a ^ b;
            b = a ^ b;
            a = a ^ b;
            System.out.println("Before: (" + xs[i] + ", " + ys[i] + ") -> After: (" + a + ", " + b + ")");
        }

        System.out.println("\n--- Bit Checks & Shifts ---");
        for (int n : xs) {
            System.out.println(
                "n=" + n
                + " | pow2=" + isPowerOfTwo(n)
                + " | setBits=" + countSetBits(n)
                + " | odd=" + isOdd(n)
                + " | *8=" + multiplyBy8(n)
                + " | /4=" + divideBy4(n)
            );
        }

        int neg = -16;
        int signedShift = neg >> 2;
        int unsignedShift = neg >>> 2;
        System.out.println("\n--- >> vs >>> on " + neg + " ---");
        System.out.println("orig: " + neg + " -> " + to32BitBinary(neg));
        System.out.println(">> 2: " + signedShift + " -> " + to32BitBinary(signedShift) + " (keeps sign bit)");
        System.out.println(">>>2: " + unsignedShift + " -> " + to32BitBinary(unsignedShift) + " (fills 0 from left)");
    }
}
