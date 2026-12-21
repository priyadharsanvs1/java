// Q3. Examination - overriding vs hiding vs compile-time selection

class Examination {
    protected double marks1;
    protected double marks2;

    Examination(double marks1, double marks2) {
        this.marks1 = marks1;
        this.marks2 = marks2;
    }

    protected double calculateResult() {
        return 0;
    }

    // static method -> can only be HIDDEN, not overridden
    static String category() {
        return "General Examination";
    }

    // final method -> cannot be overridden at all
    final String board() {
        return "University Examination Board";
    }
}

class TheoryExamination extends Examination {
    TheoryExamination(double written, double internal) { super(written, internal); }

    @Override
    protected double calculateResult() {
        return 0.80 * marks1 + 0.20 * marks2;       // 80% written + 20% internal
    }

    static String category() {                      // method HIDING
        return "Theory Examination";
    }
}

class PracticalExamination extends Examination {
    PracticalExamination(double practical, double viva) { super(practical, viva); }

    @Override
    protected double calculateResult() {
        return 0.60 * marks1 + 0.40 * marks2;       // 60% practical + 40% viva
    }
}

class ProjectExamination extends Examination {
    ProjectExamination(double project, double presentation) { super(project, presentation); }

    @Override
    protected double calculateResult() {
        return 0.70 * marks1 + 0.30 * marks2;       // 70% project + 30% presentation
    }
}

public class Q3_Examination {

    // OVERLOADED methods: chosen at COMPILE TIME using the reference type
    static void describe(Examination e)       { System.out.println("describe(Examination)"); }
    static void describe(TheoryExamination e) { System.out.println("describe(TheoryExamination)"); }

    public static void main(String[] args) {
        // Array of base type, objects of the 3 derived types
        Examination[] exams = {
            new TheoryExamination(75, 18),
            new PracticalExamination(80, 70),
            new ProjectExamination(85, 90)
        };

        System.out.println("--- Runtime dispatch (overriding) ---");
        for (Examination e : exams) {
            System.out.println(e.getClass().getSimpleName() + " -> " + e.calculateResult());
        }

        System.out.println("\n--- Examination e = new TheoryExamination(); ---");
        Examination e = new TheoryExamination(75, 18);
        System.out.println("e.calculateResult() = " + e.calculateResult()
                + "  (TheoryExamination version, chosen by ACTUAL object)");

        System.out.println("\n--- Method hiding (static) ---");
        System.out.println("e.category()                 -> " + e.category()
                + "   (reference type decides)");
        System.out.println("TheoryExamination.category() -> " + TheoryExamination.category());

        System.out.println("\n--- Compile-time method selection (overloading) ---");
        describe(e);                               // reference type is Examination
        describe(new TheoryExamination(0, 0));     // reference type is TheoryExamination
        describe((Examination) new TheoryExamination(0, 0));   // cast -> back to Examination version

        System.out.println("\n--- final method ---");
        System.out.println(e.board());
    }
}

/* ---------------------------------------------------------------
   Theory

   Examination e = new TheoryExamination(); e.calculateResult();
   -> TheoryExamination.calculateResult() runs. Instance methods are bound at
      RUNTIME (dynamic dispatch) using the ACTUAL OBJECT type.

   static in base and redefined in derived
   -> If both are static: method HIDING (no polymorphism; the REFERENCE type
      decides, so e.category() returns the base version).
      If the base is static and the derived is non-static (or vice versa):
      compile-time error.

   Base method declared final
   -> It cannot be overridden. Redefining it in a subclass gives a compile error
      ("cannot override; overridden method is final"). See board().

   Can a constructor be overridden?
   -> No. Constructors are not inherited and have the class's own name, so they
      can be overloaded but never overridden.

   Reference type or object type?
   -> Overridden instance methods: the OBJECT type decides (runtime).
      Overloaded methods, static methods and fields: the REFERENCE type decides
      (compile time).
   --------------------------------------------------------------- */
