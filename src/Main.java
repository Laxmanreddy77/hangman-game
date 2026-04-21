import java.util.ArrayList;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String[] words = {
                "pizza", "java", "computer", "college",
                "keyboard", "internet", "student", "mobile"
        };

        String word = words[(int) (Math.random() * words.length)];
        ArrayList<Character> current = new ArrayList<>();
        Set<Character> usedLetters = new HashSet<>();

        int wrongGuesses = 0;
        int maxWrong = 5;

        for (int i = 0; i < word.length(); i++) {
            current.add('_');
        }

        System.out.println("************************");
        System.out.println("Welcome to Hangman Game");
        System.out.println("************************");

        while (wrongGuesses < maxWrong && current.contains('_')) {

            System.out.println(getHangmanArt(wrongGuesses));

            System.out.print("Word: ");
            for (char ch : current) {
                System.out.print(ch + " ");
            }
            System.out.println();

            System.out.println("Used Letters: " + usedLetters);
            System.out.print("Enter a letter: ");

            char guess = sc.next().toLowerCase().charAt(0);

            if (usedLetters.contains(guess)) {
                System.out.println("Already guessed.\n");
                continue;
            }

            usedLetters.add(guess);

            if (word.indexOf(guess) >= 0) {
                for (int i = 0; i < word.length(); i++) {
                    if (word.charAt(i) == guess) {
                        current.set(i, guess);
                    }
                }
                System.out.println("Correct Guess!\n");
            } else {
                wrongGuesses++;
                System.out.println("Wrong Guess!\n");
            }
        }

        if (!current.contains('_')) {
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.print("Word: ");
            for (char ch : current) {
                System.out.print(ch + " ");
            }
            System.out.println("\nYou Win!");
        } else {
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("You Lost!");
            System.out.println("Correct Word: " + word);
        }

        sc.close();
    }

    static String getHangmanArt(int wrongGuesses) {

        return switch (wrongGuesses) {
            case 0 -> """
                    
                    
                    
                    """;

            case 1 -> """
                     O
                     
                     
                    """;

            case 2 -> """
                     O
                     |
                     
                    """;

            case 3 -> """
                     O
                    /|\\
                     
                    """;

            case 4 -> """
                     O
                    /|\\
                    /
                    """;

            case 5 -> """
                     O
                    /|\\
                    / \\
                    """;

            default -> "";
        };
    }
}