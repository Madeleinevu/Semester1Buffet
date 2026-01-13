/*
 *	Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		System.out.print("I love to learn coding remotely."); 

		Scanner input = new Scanner(System.in);
        System.out.println("\nGuess a number between 1 and 1000:");
        int number = input.nextInt();

        if (number > 500) {
            System.out.println("Too high!");
        }
        else if (number < 500) {
            System.out.println("Too low!");
        }
        else {
            System.out.println("Correct! The number was 500.");
        }
	}
}