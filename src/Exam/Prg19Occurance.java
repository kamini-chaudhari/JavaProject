package Exam;

import java.util.ArrayList;
import java.util.Scanner;
import java.util.HashMap;

public class Prg19Occurance {

	public static void main(String[] args) {
    
		HashMap<Character,Integer> Occurance = new HashMap<>();
		int count=0;
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a string: ");
		String str = sc.nextLine();

		for (int i = 0; i < str.length(); i++) 
		{
			
			char ch = str.charAt(i);
		    
			if(!Occurance.containsKey(ch)) 
		    {
		    	Occurance.put(ch, 1);
		    	
		    }
			else
			{
				int counter = Occurance.get(ch);
				
				counter = counter + 1;
				
				Occurance.put(ch, counter);
			}
		} 
        sc.close();
        System.out.println("Occurance of each character "+Occurance);
	}
}

