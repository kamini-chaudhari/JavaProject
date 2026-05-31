package Exam;

import java.util.ArrayList;
import java.util.Scanner;

public class Prg18 {

	public static void main(String[] args) {
        ArrayList<Character> Duplicate = new ArrayList<>();
		
		Scanner sc = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String str = sc.nextLine();
        
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            
           for (int j =i+1;j < str.length();j++) {
        	   char ch1 = str.charAt(j);
              if(ch==ch1) 
              {
            	 if(!Duplicate.contains(ch)) 
            	 {
            		 Duplicate.add(ch);
            	 }
            	  
              }
           
           }
        }
	  System.out.println("Duplicate char are :"+Duplicate);
	sc.close();
	}
}
