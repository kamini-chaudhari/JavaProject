package Exam;

import java.util.Scanner;

public class Prg4Palindrome {

	
	public static void main(String[] args) {
  
		
		
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter a input: ");
                
        int IntegerNumber = sc.nextInt();
		
        System.out.println("You entered: " + IntegerNumber);
        
        String NumberToString = Integer.toString(IntegerNumber);
        
		String reversed = new StringBuilder(NumberToString).reverse().toString();
     
		if(NumberToString.equals(reversed)) 
		{
		    System.out.println("It's a Palindrome");
		} else 
		{
		    System.out.println("It's Not Palindrome");
		}
	sc.close();
	}

}
