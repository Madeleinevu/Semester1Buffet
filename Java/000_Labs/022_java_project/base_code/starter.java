import java.util.*;

class starter {
    public static void main(String[] args) {
        playSlotMachine();
    }

    public static void playSlotMachine() {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        int money = 100;
        System.out.println("🎰 Welcome to the Digital Slot Machine! 🎰");
        System.out.println("You start with $" + money + ".");
        while (money > 0) {
            System.out.print("\nEnter your wager: $");
            int wager = input.nextInt();

            if (wager > money || wager <= 0) {
                System.out.println("Invalid wager. Try again.");
                continue;
            }

            int num1 = rand.nextInt(10) + 1;
            int num2 = rand.nextInt(10) + 1;
            int num3 = rand.nextInt(10) + 1;

            System.out.println("\nSpinning...");
            System.out.println("| " + num1 + " | " + num2 + " | " + num3 + " |");

            if (num1 == num2 && num2 == num3) {
                int winnings = wager * 3;
                money += winnings;
                System.out.println("🎉 JACKPOT! You won $" + winnings + "!");
            } else if (num1 == num2 || num1 == num3 || num2 == num3) {
                int winnings = wager * 2;
                money += winnings;
                System.out.println("💰 Two of a kind! You won $" + winnings + "!");
            } else {
                money -= wager;
                System.out.println("❌ No matches! You lost $" + wager + ".");
            }

            System.out.println("You now have $" + money + ".");

            if (money <= 0) {
                System.out.println("You're out of money! Game over!");
                break;
            }

            System.out.print("\nDo you want to play again? (Y/N): ");
            String response = input.next();

            if (response.equalsIgnoreCase("n") || response.equalsIgnoreCase("no")) {
                System.out.println("\nYou ended the game with $" + money + ".");
                System.out.println("Thanks for playing!");
                break;
            }
        }

        input.close();
    }
}