package folder1;

import java.util.Scanner;

public class q6 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] questions = {
                "1. Who developed Java?",
                "2. Which keyword is used to inherit a class in Java?",
                "3. Which of these is not a Java primitive data type?",
                "4. Which collection stores unique elements?",
                "5. Which method is the entry point of a Java program?"
        };

        String[][] options = {
                {"A. Microsoft", "B. Sun Microsystems", "C. Google", "D. Apple"},
                {"A. implement", "B. extends", "C. inherit", "D. super"},
                {"A. int", "B. boolean", "C. String", "D. double"},
                {"A. ArrayList", "B. LinkedList", "C. HashMap", "D. HashSet"},
                {"A. start()", "B. init()", "C. run()", "D. main()"}
        };

        char[] answers = {'B', 'B', 'C', 'D', 'D'};

        char[] userAnswers = new char[questions.length];

        int score = 0;

        System.out.println("===== Online Quiz Application =====");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("\n" + questions[i]);

            for (String option : options[i]) {
                System.out.println(option);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            userAnswers[i] = Character.toUpperCase(sc.next().charAt(0));

            if (userAnswers[i] == answers[i]) {
                score++;
            }
        }

        System.out.println("\n===== Quiz Result =====");

        System.out.println("Your Score: " + score + "/" + questions.length);

        System.out.println("\nCorrect Answers:");

        for (int i = 0; i < answers.length; i++) {
            System.out.println("Question " + (i + 1) + ": " + answers[i]);
        }

        double percentage = (score * 100.0) / questions.length;

        System.out.printf("\nPercentage: %.2f%%\n", percentage);

        if (percentage >= 60) {
            System.out.println("Result: PASS 🎉");
        } else {
            System.out.println("Result: FAIL");
        }

        sc.close();
    }
}
