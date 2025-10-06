import java.util.Scanner;

public class Ass01_RockPaperScissors {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String playerA;
        String playerB;
        String playAgain;

        do {
            System.out.println("\n=== ROCK PAPER SCISSORS ===");

            do {
                System.out.print("Player A, enter your move [R/P/S]: ");
                playerA = scanner.nextLine().trim().toUpperCase();
            } while (!playerA.equals("R") && !playerA.equals("P") && !playerA.equals("S"));

            do {
                System.out.print("Player B, enter your move [R/P/S]: ");
                playerB = scanner.nextLine().trim().toUpperCase();
            } while (!playerB.equals("R") && !playerB.equals("P") && !playerB.equals("S"));

            System.out.println("\nPlayer A chose: " + playerA);
            System.out.println("Player B chose: " + playerB);
            System.out.println();

            if (playerA.equals(playerB)) {
                if (playerA.equals("R")) {
                    System.out.println("Rock vs Rock - It's a Tie!");
                } else if (playerA.equals("P")) {
                    System.out.println("Paper vs Paper - It's a Tie!");
                } else {
                    System.out.println("Scissors vs Scissors - It's a Tie!");
                }
            } else if (playerA.equals("R") && playerB.equals("S")) {
                System.out.println("Rock breaks Scissors");
                System.out.println("Player A wins!");
            } else if (playerB.equals("R") && playerA.equals("S")) {
                System.out.println("Rock breaks Scissors");
                System.out.println("Player B wins!");
            } else if (playerA.equals("P") && playerB.equals("R")) {
                System.out.println("Paper covers Rock");
                System.out.println("Player A wins!");
            } else if (playerB.equals("P") && playerA.equals("R")) {
                System.out.println("Paper covers Rock");
                System.out.println("Player B wins!");
            } else if (playerA.equals("S") && playerB.equals("P")) {
                System.out.println("Scissors cuts Paper");
                System.out.println("Player A wins!");
            } else if (playerB.equals("S") && playerA.equals("P")) {
                System.out.println("Scissors cuts Paper");
                System.out.println("Player B wins!");
            }

            System.out.print("\nPlay again? [Y/N]: ");
            playAgain = scanner.nextLine().trim();

        } while (playAgain.equalsIgnoreCase("Y"));

        System.out.println("\nThanks for playing!");
        scanner.close();
    }
}
