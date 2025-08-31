import java.io.*;
import java.util.ArrayList;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args){
        //Java Hangman Game

        Random random = new Random();
        String filePath = "src/test.txt";
        ArrayList<String> words = new ArrayList<>();
        try( BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = reader.readLine()) != null) {
                words.add(line);
            }
        } catch (
                FileNotFoundException e) {
            System.out.println("Could not locate file");
        } catch (
                IOException e) {
            System.out.println("Something went wrong");
        }

        int randomIndex = random.nextInt(words.size());
        String randomWord = words.get(randomIndex);

        Scanner scanner = new Scanner(System.in);
        ArrayList<Character> wordState = new ArrayList<>();
        int wrongGuesses = 0;

        for(int i = 0; i < randomWord.length(); i++){
            wordState.add('_');
        }

        System.out.println("************************");
        System.out.println("Welcome to JAVA hangman!");
        System.out.println("************************");

        while(wrongGuesses < 7){
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.print("Word: ");
            for(char c : wordState){
                System.out.print(c + " ");
            }
            System.out.println();

            System.out.print("Guess a letter: ");
            char guess = scanner.next().toLowerCase().charAt(0);

            if(randomWord.indexOf(guess) >= 0){
                System.out.println("Correct guess!\n");

                for(int i = 0; i < randomWord.length(); i++){
                    if(randomWord.charAt(i) == guess){
                        wordState.set(i,guess);
                    }
                }

                if(!wordState.contains('_')){
                    System.out.println(getHangmanArt(wrongGuesses));
                    System.out.println("You WIN!");
                    System.out.println("The word was: " + randomWord);
                    break;
                }

            }else{
                wrongGuesses++;
                System.out.println("Wrong guess!\n");
            }
        }

        if(wrongGuesses >= 7){
            System.out.println(getHangmanArt(wrongGuesses));
            System.out.println("GAME OVER!");
            System.out.println("The word was: " + randomWord);
        }



        scanner.close();

    }

    static String getHangmanArt(int wrongGuesses) {
            return switch (wrongGuesses) {
                case 0 -> """
                          """;
                case 1 -> """
                  _______
                 |       |
                 """;
                case 2 -> """
                  _______
                 |       |
                 |       O
                 """;
                case 3 -> """
                  _______
                 |       |
                 |       O
                 |       |
                 """;
                case 4 -> """
                  _______
                 |       |
                 |       O
                 |      /|
                 """;
                case 5 -> """
                  _______
                 |       |
                 |       O
                 |      /|\\
                 """;
                case 6 -> """
                  _______
                 |       |
                 |       O
                 |      /|\\
                 |      /
                 """;
                case 7 -> """
                  _______
                 |       |
                 |       O
                 |      /|\\
                 |      / \\
                 """;
                default -> "";
            };
    }

}