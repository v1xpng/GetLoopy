import java.util.Random;
import java.util.Scanner;

public class DieRoller {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Random rand = new Random();
        {
            int die1;
            int die2;
            int die3;
            int sum;
            int rollCount = 0;
            String choice;
            do {
                rollCount = 0;
                boolean triple = false;

                System.out.printf("%-6s %-6s %-6s %-6s %-6s%n", "Roll", "Die1", "Die2", "Die3", "Sum");
                System.out.println("----------------------------------------------------------");

                while (!triple) {
                    rollCount++;
                    die1 = rand.nextInt(6) + 1;
                    die2 = rand.nextInt(6) + 1;
                    die3 = rand.nextInt(6) + 1;
                    sum = die1 + die2 + die3;

                    System.out.printf("%-6d %-6d %-6d %-6d %-6d%n", rollCount, die1, die2, die3, sum);

                    if (die1 == die2 && die2 == die3) {
                        triple = true;
                        System.out.println("Triple! It took " + rollCount + " rolls to get it!");
                    }
                }
                System.out.println("Would you like to roll again? [Y/N]: ");
                choice = in.nextLine();
                System.out.println();
            }
            while (choice.equalsIgnoreCase("Y"));
            System.out.println("Thanks for playing!");
        }
    }
}