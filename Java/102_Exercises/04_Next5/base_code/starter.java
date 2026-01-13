/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/
import java.util.Scanner;

class starter {
	public static void main(String args[]) {
Scanner sc = new Scanner(System.in);
System.out.println("Please enter a number:");
int item1 = sc.nextInt();
System.out.println("Here are the next 5 numbers!");
System.out.print(item1 + 1);
System.out.print(item1 + 2);
System.out.print(item1 + 3);
System.out.print(item1 + 4);
System.out.println(item1 + 5);

System.out.println("Here are the next 5 multiples of 5");
System.out.print(item1 * 2);
System.out.print(item1 * 3);
System.out.print(item1 * 4);
System.out.print(item1 * 5);
System.out.println(item1 * 6);

System.out.println("Here is 5 divided by 100!");
System.out.println(item1/100.0 );
System.out.println("Here is 5 divided by 10!");
System.out.println(item1/10.0 );

	} 
}
