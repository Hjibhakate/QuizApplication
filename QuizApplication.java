import java.util.Scanner;

public class QuizApplication {

    // Class to represent a Question
    static class Question {
        String question;
        String[] options;
        int correctAnswerIndex;

        // Constructor to initialize a question
        public Question(String question, String[] options, int correctAnswerIndex) {
            this.question = question;
            this.options = options;
            this.correctAnswerIndex = correctAnswerIndex;
        }

        // Method to display the question and options
        public void displayQuestion() {
            System.out.println(question);
            for (int i = 0; i < options.length; i++) {
                System.out.println((i + 1) + ". " + options[i]);
            }
        }

        // Method to check if the given answer is correct
        public boolean checkAnswer(int userAnswer) {
            return userAnswer == correctAnswerIndex;
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Sample questions
        Question[] questions = {
            new Question("What is the capital of France?", 
                         new String[] {"Berlin", "Madrid", "Paris", "Rome"}, 
                         3),
            new Question("Who wrote 'Hamlet'?", 
                         new String[] {"Shakespeare", "Dickens", "Austen", "Hemingway"}, 
                         1),
            new Question("Which planet is known as the Red Planet?", 
                         new String[] {"Earth", "Mars", "Jupiter", "Saturn"}, 
                         2),
            new Question("Which element's chemical symbol is 'O'?", 
                         new String[] {"Oxygen", "Osmium", "Ozone", "Opium"}, 
                         1),
            new Question("What is the largest mammal?", 
                         new String[] {"Elephant", "Blue Whale", "Giraffe", "Shark"}, 
                         2)
        };

        int score = 0;

        // Quiz loop
        for (Question q : questions) {
            q.displayQuestion();

            System.out.print("Your answer (1-4): ");
            int userAnswer = scanner.nextInt();

            if (q.checkAnswer(userAnswer)) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! The correct answer was: " + q.options[q.correctAnswerIndex - 1] + "\n");
            }
        }

        // Final score
        System.out.println("Quiz Over! Your final score is: " + score + "/" + questions.length);
    }
}
