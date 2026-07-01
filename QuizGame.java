import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int score = 0;

        String[] questions = {
            "What is the capital of France?\n1. Berlin 2. Madrid 3. Paris 4. Rome",
            "Which language is used to build Android apps traditionally?\n1. Python 2. Java 3. Swift 4. Ruby",
            "What does CPU stand for?\n1. Central Process Unit 2. Central Processing Unit 3. Computer Processing Unit 4. Central Processor Utility",
            "Which of these is NOT a programming language?\n1. Java 2. Python 3. HTML 4. Banana"
        };

        int[] correctAnswers = {3, 2, 2, 4};

        for (int i = 0; i < questions.length; i++) {
            System.out.println("\nQuestion " + (i + 1) + ": " + questions[i]);
            System.out.print("Your answer (1-4): ");
            int answer = scanner.nextInt();

            if (answer == correctAnswers[i]) {
                System.out.println("Correct!");
                score++;
            } else {
                System.out.println("Wrong! The correct answer was " + correctAnswers[i]);
            }
        }

        System.out.println("\n--- Quiz Finished ---");
        System.out.println("Your final score: " + score + "/" + questions.length);

        scanner.close();
    }
}
