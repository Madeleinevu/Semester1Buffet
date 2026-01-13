/*
 *	Author:
 *  Date:
 *	Collaborator(s): 
*/

import java.util.Scanner;

class starter {
	public static void main(String args[]) {
	Scanner sc = new Scanner(System.in);
	System.out.println("Please type in a word:");
	String word = sc.nextLine();
	
	if(word.equals("cat")){
		System.out.println("     /\\-------/\\");
        System.out.println("   >/  o  w  o  \\<");
        System.out.println("(----U--------U-----)");
        System.out.println("|-__-__-__-__-__-_- |");
        System.out.println("|- - -- -==- - - - -|");
        System.out.println("|                   |");
        System.out.println("|                   |");
        System.out.println("/__---------------__\\");

	
	
	}
	else if(word.equals("box")){
		
	}
	else if(word.equals("face")){
		
	}
	else{
		System.out.println("Invalid input! Enter another word");
	}
	    

	}
}
