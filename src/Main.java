import java.util.Scanner;
import java.util.Random;
public class Main {
    static Random random = new Random();
    public static void main(String[] args){
        //JAVA SLOT MACHINE
        Scanner scanner = new Scanner(System.in);

        //Declare Variables
        int balance = 100;
        int bet;
        int payout;
        String[] row;
        String playAgain;

        System.out.println("**********************");
        System.out.println("Welcome to Java Slots");
        System.out.println("Symbols: 🍒 🍉 🍋 🔔 ⭐️");
        System.out.println("**********************");
        //Play If Balance > 0, no money means can't play
        while (balance > 0){
            System.out.println("Current balance: $" + balance);
            System.out.print("How much would you like to bet?: ");
            bet = scanner.nextInt();
            scanner.nextLine();
            if (bet > balance){
                System.out.println("You ain't got money for that");
                continue;
            }else if (bet <= 0) {
                System.out.println("Bet must be greater that 0");
                continue;
            }else{
                    balance -= bet;
                    //System.out.println("$" + balance);

            }

            System.out.println("Spinning...");
            row = spinRow();
            printRow(row);
            payout = getPayout(row, bet);
            if(payout > 0){
                System.out.println("You Won $" + payout);
                balance += payout;
            }else{
                System.out.println("Sorry you lost this round!");
            }

            System.out.print("Would you like to play again (Y/N): ");
            playAgain = scanner.nextLine().toLowerCase();

            if(playAgain.equals("n")){
                System.out.println("**********************");
                System.out.println("Thanks for Playing!");
                System.out.println("Your Final Balance is $" + balance);
                System.out.println("**********************");
                break;
            }

        }


    }
    static String[] spinRow(){
        String[] symbols = {"🍒", "🍉" , "🍋" ,"🔔" , "⭐️"};
        String[] row = new String[3];

        for(int i = 0; i < 3; i++){
            row[i] = symbols[random.nextInt(symbols.length)];
        }
        return row;
    }

    static void printRow(String[] row){
        System.out.println("**********************");
        System.out.println(" " + String.join(" | ", row));
        System.out.println("**********************");
    }

    static int getPayout(String[] row, int bet){
        if(row[0].equals(row[1]) && row[1].equals(row[2])){
            return switch(row[0]){
                case "🍒" -> bet * 3;
                case "🍉" -> bet * 4;
                case "🍋" -> bet * 5;
                case "🔔" -> bet * 10;
                case "⭐️" -> bet * 20;
                default -> 0;
            };
        } else if(row[0].equals(row[1])) {
            return switch (row[0]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐️" -> bet * 10;
                default -> 0;
            };
        } else if (row[1].equals(row[2])){
            return switch (row[1]) {
                case "🍒" -> bet * 2;
                case "🍉" -> bet * 3;
                case "🍋" -> bet * 4;
                case "🔔" -> bet * 5;
                case "⭐️" -> bet * 10;
                default -> 0;
            };
        }
        return 0;
    }
}