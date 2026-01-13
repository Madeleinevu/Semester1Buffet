/*
    Lecture note example - Input!!
*/
import java.util.Scanner;
class LectureInput{
    public static void main(String args[]) {
        // Your Code Goes here!
        Scanner sc = new Scanner(System.in);
        System.out.println(".🍝 Welcome to Maddie's Italian restraunt.🍝 ");
        System.out.println("Here's our menu:");
        System.out.println("1. Alfredo Pasta - $22.00");
        System.out.println("2.🍝 Marinara Pasta - $18.00");
        System.out.println("3. Calamari Pasta - $25.00");
        System.out.println("4.🥤Iced Lemonade -$2.99");
      
        System.out.println("What's the name of the order?");
        String name = sc.nextLine();
        System.out.println("How many alfredo pastas?");
        int item1 = sc.nextInt();
        System.out.println("How many Marinara Pasta");
        int item2 = sc.nextInt();
        System.out.println("How many Calamari Pasta?");
        int item3 = sc.nextInt();
        System.out.println("How many iced lemonades?");
        int item4 = sc.nextInt();
        
        System.out.println("How much would you like to tip?");
        double tip =sc.nextDouble();
        
        System.out.println();
        System.out.println("-----------------------------");
        System.out.println(name +"s Receipt");
        double price1 = item1 * 22.00;
        double price2 = item2 * 18.00;
        double price3 = item3 * 25.00;
        double price4 = item4 * 2.99;
        System.out.println(item1 + " x Alfredo Pasta = $" + price1);
        System.out.println(item2 + " x Marinara Pasta = $"+ price2);
        System.out.println(item3 + " x Calamari Pasta = $" + price3);
        System.out.println(item4 + " x Iced Lemonade = $" + price4);
        
        double total = price1 + price2 + price3 + price4 + tip;
        System.out.println("---------------------------");
        System.out.println("The Grand Total is - " + total);
        
	}
}
