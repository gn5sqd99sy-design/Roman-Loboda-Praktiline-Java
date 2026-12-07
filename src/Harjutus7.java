import java.util.Scanner;

public class Harjutus7 {
    public static void main(String[] args) {
        String[] parts = {"a spark plug", "a spare mirror", "a headlight bulb", "an oil filter"};
        int boxNumber;
        try (Scanner input = new Scanner(System.in)) {
            System.out.println("Choose a parts box from 1 to " + parts.length + ":");
            if (!input.hasNextInt()) {
                System.out.println("Please enter a whole number.");
                return;
            }
            boxNumber = input.nextInt();
        }

        if (boxNumber < 1 || boxNumber > parts.length) {
            System.out.println("That box does not exist.");
            return;
        }
        System.out.println("You found " + parts[boxNumber - 1] + "!");
        System.out.println("Boxes left closed: " + (parts.length - 1));
    }
}
