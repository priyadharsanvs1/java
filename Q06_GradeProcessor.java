import java.util.Scanner;

public class Q06_GradeProcessor {

    static boolean checkSubject(String label, int mark, StringBuilder trace) {
        if (trace.length() > 0) {
            trace.append(", ");
        }
        trace.append(label).append(":").append(mark >= 35 ? "ok" : "low");
        return mark >= 35;
    }

    static void processStudent(String name, int m1, int m2, int m3, double w1, double w2, double w3) {
        double avg = m1 * w1 + m2 * w2 + m3 * w3;
        char grade = (avg >= 90) ? 'A'
                   : (avg >= 75) ? 'B'
                   : (avg >= 60) ? 'C' : 'F';

        StringBuilder trace = new StringBuilder();
        boolean passed = (avg >= 40) && (
                (checkSubject("S1", m1, trace) && checkSubject("S2", m2, trace))
             || (checkSubject("S1", m1, trace) && checkSubject("S3", m3, trace))
             || (checkSubject("S2", m2, trace) && checkSubject("S3", m3, trace))
        );

        String evaluated = trace.length() == 0
                ? "none (&& short-circuited because avg < 40)"
                : trace.toString();

        System.out.printf("%-8s | marks=[%d, %d, %d] | avg=%.2f | grade=%c | pass=%-5s | checks=[%s]%n",
                name, m1, m2, m3, avg, grade, passed, evaluated);
    }

    public static void main(String[] args) {
        String input = ""
                + "Aarav  94 90 88 0.3 0.3 0.4\n"
                + "Diya   78 80 72 0.2 0.4 0.4\n"
                + "Kabir  30 60 70 0.3 0.3 0.4\n"
                + "Meera  20 95 25 0.5 0.2 0.3\n";

        Scanner sc = new Scanner(input);
        while (sc.hasNext()) {
            String name = sc.next();
            int m1 = sc.nextInt();
            int m2 = sc.nextInt();
            int m3 = sc.nextInt();
            double w1 = sc.nextDouble();
            double w2 = sc.nextDouble();
            double w3 = sc.nextDouble();
            processStudent(name, m1, m2, m3, w1, w2, w3);
        }
        sc.close();
    }
}
