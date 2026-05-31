package Exam;

import java.util.Scanner;

public class Prg4PalindromeStringNumber {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter a String or Integer: ");

		String data = sc.nextLine();

		String reversed = new StringBuilder(data).reverse().toString();

		if(data.equals(reversed)) 
		{
			System.out.println("It's a Palindrome");
		} 
		else 
		{
			System.out.println("It's Not Palindrome");
		}
		sc.close();
	}

}
