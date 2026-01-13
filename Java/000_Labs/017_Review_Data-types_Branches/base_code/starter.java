/*
 *  Author:  
 *  Date: 
*/

import java.util.Scanner;

class starter {
    public static void main(String args[]) {
        // the string "I love to learn coding remotely." will appear in
        // the command window when you compile and run this program.
        System.out.println("I love to learn coding remotely."); 
        
        Scanner input = new Scanner(System.in);
        
        // Character info
        System.out.print("Enter character name: ");
        String name = input.nextLine();
        
        System.out.print("Enter character title: ");
        String title = input.nextLine();
        
        System.out.println("Choose your role (Warrior, Mage, Rogue, etc.): ");
        String role = input.nextLine();
        
        // Points
        int points = 20;
        int strength = 0, dexterity = 0, intelligence = 0, charisma = 0;
        
        // Allocate stats
        strength = allocatePoints(input, "Strength (max 10)", points);
        points -= strength;
        
        dexterity = allocatePoints(input, "Dexterity (max 10)", points);
        points -= dexterity;
        
        intelligence = allocatePoints(input, "Intelligence (max 10)", points);
        points -= intelligence;
        
        charisma = allocatePoints(input, "Charisma (max 10)", points);
        points -= charisma;
        
        // Summary
        System.out.println("\n--- Character Summary ---");
        System.out.println("Name: " + name);
        System.out.println("Title: " + title);
        System.out.println("Role: " + role);
        System.out.println("Strength: " + strength);
        System.out.println("Dexterity: " + dexterity);
        System.out.println("Intelligence: " + intelligence);
        System.out.println("Charisma: " + charisma);
        
        if (points > 0) {
            System.out.println("Unused points: " + points);
        }
    }
    
    public static int allocatePoints(Scanner input, String statName, int pointsLeft) {
        int stat = 0;
        while (true) {
            System.out.println(statName + " (Points left: " + pointsLeft + "): ");
            int allocation = input.nextInt();
            
            if (allocation > 10) {
                System.out.println("Error: Cannot allocate more than 10 points!");
            } else if (allocation > pointsLeft) {
                System.out.println("Error: Not enough points left!");
            } else if (allocation < 0) {
                System.out.println("Error: Must allocate at least 0 points.");
            } else {
                stat = allocation;
                break;
            }
        }
        return stat;
    }
}
