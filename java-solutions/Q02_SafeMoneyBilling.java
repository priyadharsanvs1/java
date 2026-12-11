class Billing {
    long toPaise(String rupees) {
        if (rupees == null || rupees.trim().isEmpty()) {
            throw new IllegalArgumentException("Empty amount");
        }
        String s = rupees.trim();
        boolean negative = false;
        if (s.charAt(0) == '-') {
            negative = true;
            s = s.substring(1);
        }

        int dot = s.indexOf('.');
        String wholePart = (dot == -1) ? s : s.substring(0, dot);
        String fracPart = (dot == -1) ? "" : s.substring(dot + 1);

        if (wholePart.isEmpty()) {
            wholePart = "0";
        }
        if (fracPart.length() > 2) {
            throw new IllegalArgumentException("Too many decimal places: " + rupees);
        }
        while (fracPart.length() < 2) {
            fracPart += "0";
        }

        long whole = Long.parseLong(wholePart);
        long frac = Long.parseLong(fracPart);
        long result = whole * 100 + frac;
        return negative ? -result : result;
    }

    long applyDiscount(long paise, int percent) {
        long discount = (paise * percent + 50) / 100;
        return paise - discount;
    }

    long addGst(long paise, int rate) {
        long tax = (paise * rate + 50) / 100;
        return paise + tax;
    }

    String format(long paise) {
        String sign = paise < 0 ? "-" : "";
        long abs = Math.abs(paise);
        long rs = abs / 100;
        long p = abs % 100;
        return sign + "Rs. " + rs + "." + (p < 10 ? "0" + p : String.valueOf(p));
    }
}

public class Q02_SafeMoneyBilling {
    public static void main(String[] args) {
        Billing billing = new Billing();

        double dSum = 0.1 + 0.2;
        long pSum = billing.toPaise("0.1") + billing.toPaise("0.2");
        System.out.println("double 0.1 + 0.2 = " + dSum);
        System.out.println("paise  0.1 + 0.2 = " + billing.format(pSum) + " (" + pSum + " paise)");
        System.out.println();

        String[] prices = { "199.99", "349.50", "125.75" };
        long subtotal = 0;
        for (int i = 0; i < prices.length; i++) {
            long item = billing.toPaise(prices[i]);
            subtotal += item;
            System.out.println("Item " + (i + 1) + ": " + billing.format(item));
        }

        long afterDiscount = billing.applyDiscount(subtotal, 12);
        long finalBill = billing.addGst(afterDiscount, 18);

        System.out.println("Subtotal:       " + billing.format(subtotal));
        System.out.println("After 12% off:  " + billing.format(afterDiscount));
        System.out.println("After 18% GST:  " + billing.format(finalBill));
    }
}
