/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
		// the string "I love to learn coding remotely." will appear in
		// the command window when you compile and run this program.
		System.out.println("Enter 2 numbers to create a range for your random number"); 
		Scanner sc = new Scanner(System.in);
		System.out.println("Please enter an integer:");
		int item1 = sc.nextInt();
		System.out.println("Please enter another integer (bigger than the first):");
		int item2 = sc.nextInt();
		System.out.println("Your range is " + item1 + " to " + item2);
		System.out.println("Here are 5 numbers generated in that range.");
		System.out.print((int)(Math.random()*(item2-item1)+item1));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(item2-item1)+item1));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(item2-item1)+item1));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(item2-item1)+item1));
		System.out.print(", ");
		System.out.print((int)(Math.random()*(item2-item1)+item1));
		

		
		
	}
}
