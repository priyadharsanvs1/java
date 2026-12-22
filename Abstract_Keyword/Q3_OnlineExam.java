// Q3. Online Examination Platform

abstract class Question {
    private final String text;
    private final int maxMarks;                // fixed after creation

    Question(String text, int maxMarks) {
        this.text = text;
        this.maxMarks = maxMarks;
    }

    int getMaxMarks() { return maxMarks; }

    // evaluation differs by question type
    abstract double evaluate(String answer);

    // standard display format for every question
    final void display() {
        System.out.println("[" + getClass().getSimpleName() + "] " + text + " (" + maxMarks + " marks)");
    }
}

class MultipleChoiceQuestion extends Question {
    private final String correctOption;

    MultipleChoiceQuestion(String text, int marks, String correctOption) {
        super(text, marks);
        this.correctOption = correctOption;
    }

    @Override
    double evaluate(String answer) {
        return answer.equalsIgnoreCase(correctOption) ? getMaxMarks() : 0;
    }
}

class DescriptiveQuestion extends Question {
    private final String[] keywords;

    DescriptiveQuestion(String text, int marks, String... keywords) {
        super(text, marks);
        this.keywords = keywords;
    }

    @Override
    double evaluate(String answer) {
        int found = 0;
        for (String k : keywords) {
            if (answer.toLowerCase().contains(k.toLowerCase())) found++;
        }
        return (double) found / keywords.length * getMaxMarks();   // marks by keyword coverage
    }
}

public class Q3_OnlineExam {
    public static void main(String[] args) {
        Question q1 = new MultipleChoiceQuestion("Which keyword stops inheritance? (a) final (b) static", 2, "a");
        Question q2 = new DescriptiveQuestion("Explain abstraction in Java.", 10,
                "hide", "implementation", "abstract class", "interface");

        q1.display();
        System.out.println("Score: " + q1.evaluate("a"));

        q2.display();
        System.out.println("Score: " + q2.evaluate(
                "Abstraction will hide the implementation using an abstract class."));
    }
}
