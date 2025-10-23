import java.util.Random;
import java.util.Scanner;
public class CrapsGame {
        public static void main(String[] args) {
            Scanner input = new Scanner(System.in);
            Random rand = new Random();

            boolean playAgain = true;

            System.out.println("🎲 Welcome to the Craps Game! 🎲");

            while (playAgain) {
                System.out.println("\nPress ENTER to roll the dice...");
                input.nextLine();

                int die1 = rollDie(rand);
                int die2 = rollDie(rand);
                int sum = die1 + die2;

                System.out.println("You rolled: " + die1 + " + " + die2 + " = " + sum);

                // Determine the result of the first roll
                if (sum == 2 || sum == 3 || sum == 12) {
                    System.out.println("You crapped out! 😢 You lose.");
                } else if (sum == 7 || sum == 11) {
                    System.out.println("You rolled a natural! 🎉 You win!");
                } else {
                    int point = sum;
                    System.out.println("The point is set to " + point + ".");
                    System.out.println("Keep rolling until you hit your point (" + point + ") to win, or roll a 7 to lose.");

                    boolean roundOver = false;
                    while (!roundOver) {
                        System.out.println("\nPress ENTER to roll again...");
                        input.nextLine();

                        die1 = rollDie(rand);
                        die2 = rollDie(rand);
                        sum = die1 + die2;

                        System.out.println("You rolled: " + die1 + " + " + die2 + " = " + sum);

                        if (sum == point) {
                            System.out.println("🎯 You made your point! You win!");
                            roundOver = true;
                        } else if (sum == 7) {
                            System.out.println("💀 You rolled a 7! You lose!");
                            roundOver = true;
                        } else {
                            System.out.println("Trying for point...");
                        }
                    }
                }

                // Ask user if they want to play again
                System.out.print("\nWould you like to play again? (y/n): ");
                String response = input.nextLine().trim().toLowerCase();
                playAgain = response.equals("y") || response.equals("yes");
            }

            System.out.println("\nThanks for playing Craps! Goodbye!");
            input.close();
        }

        // Helper method to simulate a die roll (1-6)
        private static int rollDie(Random rand) {
            return rand.nextInt(6) + 1;
        }
    }
