 import java.io.*;
import java.util.*;

public class mathpaz {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // --- Take player name and difficulty level ---
            System.out.print("Enter your name: ");
            String name = sc.nextLine();

            System.out.print("Enter difficulty level (easy/medium/hard): ");
            String level = sc.nextLine();

            int score = 0;

            // --- Read questions from file ---
            File file = new File("questions.txt");
            Scanner fileReader = new Scanner(file);

            System.out.println("\n--- Math Puzzle Started ---");

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine().trim();

                // Each line: "3 + 4 = 7"
                String[] parts = line.split("=");

                String question = parts[0].trim();  // "3 + 4"
                int correctAnswer = Integer.parseInt(parts[1].trim());

                // Show question to user
                System.out.print(question + " = ");
                int userAnswer = sc.nextInt();

                // Check answer
                if (userAnswer == correctAnswer) {
                    System.out.println("Correct!\n");
                    score++;
                } else {
                    System.out.println("Incorrect! Correct answer is: " + correctAnswer + "\n");
                }
            }

            fileReader.close();

            // --- Save score to file ---
            FileWriter fw = new FileWriter("score.txt", true);
            fw.write("Player: " + name + ", Level: " + level + ", Score: " + score + "\n");
            fw.close();

            System.out.println("Game Over!");
            System.out.println("Your Score: " + score);
            System.out.println("Score saved to score.txt");

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}
