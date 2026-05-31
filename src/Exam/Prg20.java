
//WJP to find total number of repeated integers, uppercase and lowercase character in the give string
package Exam;

import java.util.Scanner;
import java.util.HashMap;

public class Prg20 {

	public static void main(String[] args) {


		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();

		int RepeatedIntCount = 0;
		int upperCount = 0;
		int lowerCount = 0;
		
		HashMap<Integer, Integer> NumberCount = new HashMap();

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (ch >= '0' && ch <= '9') {
				int number = (int) ch;
				
				if(!NumberCount.containsKey(number))
				{
					NumberCount.put(number, 1);
				}
				else
				{
					int counter = NumberCount.get(number);
					counter = counter + 1;
					NumberCount.put(number, counter);
				}
			} else if (ch >= 'A' && ch <= 'Z') {
				upperCount++;
			} else if (ch >= 'a' && ch <= 'z') {
				lowerCount++;    
			}
		}
		
		for(Integer key : NumberCount.keySet())
		{
			if(NumberCount.get(key) != 1)
			{
				RepeatedIntCount++;
			}
		}
		
		System.out.println("Total Digits Repeated : " + RepeatedIntCount);
		System.out.println("Uppercase Letters : " + upperCount);
		System.out.println("Lowercase Letters : " + lowerCount);
		sc.close();


	}

}
