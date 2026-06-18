import java.util.Random;
import java.util.Scanner;

public class Main {
    static void main(String[] args) {

//        ROCK PAPER SCISSORSR GAME

        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        String[] choices = {"rock", "paper", "scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain = "yes";

        while (playAgain.equals("yes")) {
            IO.print("Enter your move (rock, paper, scissors): ");
            playerChoice = scanner.nextLine().toLowerCase();

            if (!playerChoice.equals("rock") && !playerChoice.equals("paper") && !playerChoice.equals("scissors")) {
                IO.println("Invalid choice!");
            } else {
                computerChoice = choices[random.nextInt(choices.length)];
                IO.println("Computer choice: " + computerChoice);

                if (playerChoice.equals(computerChoice)) {
                    IO.println("It's a tie!");
                } else if (playerChoice.equals("rock") && computerChoice.equals("scissors") || playerChoice.equals("paper") && computerChoice.equals("rock") || playerChoice.equals("scissors") && computerChoice.equals("paper")) {
                    IO.println("You win!");
                } else {
                    IO.println("You lose!");
                }
                IO.print("Want to play again? (yes/no): ");
                playAgain = scanner.nextLine().toLowerCase();
            }


        }


        scanner.close();
    }
}
