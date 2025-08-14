import java.util.Scanner;
import java.util.Random;
public class Main {
    static Scanner scanner = new Scanner(System.in);
    static Random random = new Random();
    public static void main(String[] args){
        //ROCK PAPER SCISSORS
        // way to input rock paper or scissors (return invalid of not one of those) - check
        // way to have the computer choose a random scenario
        //check who won
        // return win if win
        // give option to play until you click no - check

        boolean activeGame = true;
        String playerChoice;
        String computerChoice;


        while (activeGame) {
            System.out.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();
            if (playerChoice.equals("rock") || playerChoice.equals("paper") || playerChoice.equals("scissors")){
                computerChoice = computerSelection();
                System.out.println("Computer Choice: " + computerChoice);
                whoWon(playerChoice, computerChoice);
                activeGame = playAgain(activeGame);
            } else {
                System.out.println("INVALID CHOICE!");
            }

        }

        System.out.println("Thanks For Playing!");

        scanner.close();

    }
    public static boolean playAgain(boolean activeGame){
        String playAgain;
        System.out.print("Play again? (yes/no): ");
        playAgain = scanner.nextLine().toLowerCase();
        switch (playAgain){
            case "yes" -> activeGame = true;
            case "no" -> activeGame = false;
            default -> System.out.println("Invalid value!");
        }

        return activeGame;
    }

    public static String computerSelection(){
        String[] options = {"rock", "paper", "scissors"};
        int randomChoice = random.nextInt(0,3);
        return options[randomChoice];
    }

    public static void whoWon (String playerChoice, String computerChoice){
        String[][] gameScenarios = {{"rock", "scissors"}, {"scissors", "paper"}, {"paper", "rock"}};
        if (playerChoice.equals(computerChoice)){
            System.out.println("TIE!");
            return;
        }

        for(String[] scenario: gameScenarios){
            if (scenario[0].equals(playerChoice) && scenario[1].equals(computerChoice)) {
                System.out.println("WINNER!");
                return;
            }
            if (scenario[1].equals(playerChoice) && scenario[0].equals(computerChoice)) {
                System.out.println("LOSER!");
                return;
            }
        }

    }
}