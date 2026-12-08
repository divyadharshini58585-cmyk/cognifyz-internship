import java.util.Scanner;

public class QuizGame {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int score = 0;

        System.out.println("===== SIMPLE QUIZ GAME =====");

        System.out.println("\n1. What is the capital of India?");
        System.out.println("A. Mumbai");
        System.out.println("B. Delhi");
        System.out.println("C. Chennai");
        System.out.print("Your answer: ");
        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase("B")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong!");
        }

        System.out.println("\n2. Which language is used for Android development?");
        System.out.println("A. Java");
        System.out.println("B. HTML");
        System.out.println("C. SQL");
        System.out.print("Your answer: ");
        answer = sc.nextLine();

        if (answer.equalsIgnoreCase("A")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong!");
        }

        System.out.println("\n3. What does CPU stand for?");
        System.out.println("A. Central Processing Unit");
        System.out.println("B. Computer Personal Unit");
        System.out.println("C. Central Program Utility");
        System.out.print("Your answer: ");
        answer = sc.nextLine();

        if (answer.equalsIgnoreCase("A")) {
            System.out.println("Correct!");
            score++;
        } else {
            System.out.println("Wrong!");
        }

        System.out.println("\n===== RESULT =====");
        System.out.println("Your score: " + score + "/3");

        if (score == 3) {
            System.out.println("Excellent!");
        } else if (score == 2) {
            System.out.println("Good job!");
        } else {
            System.out.println("Keep practicing!");
        }

        sc.close();
    }
}