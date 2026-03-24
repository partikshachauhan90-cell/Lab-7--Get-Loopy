import java.util.Random;
import java.util.Scanner;

public class DieRoller {

    public static void main(String[] args) {

        Random rand = new Random();
        Scanner input = new Scanner(System.in);

        char choice = 'y';

        while (choice == 'y' || choice == 'Y') {

            System.out.println("Roll\tDie1\tDie2\tDie3\tSum");
            System.out.println("------------------------------------------------");

            int roll = 1;

            while (true) {

                int die1 = rand.nextInt(6) + 1;
                int die2 = rand.nextInt(6) + 1;
                int die3 = rand.nextInt(6) + 1;

                int sum = die1 + die2 + die3;

                System.out.printf("%3d\t%4d\t%4d\t%4d\t%4d\n",
                        roll, die1, die2, die3, sum);

                if (die1 == die2 && die2 == die3) {
                    System.out.println("Triple rolled!");
                    break;
                }

                roll++;
            }

            System.out.print("\nRoll again? (y/n): ");
            choice = input.next().charAt(0);
            System.out.println();
        }

        input.close();
    }
}