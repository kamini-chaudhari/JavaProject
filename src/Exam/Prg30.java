package Exam;

import java.util.ArrayList;

public class Prg30 {

	public static boolean IsPelindrome(String s)
	{
		String reversed = new StringBuilder(s).reverse().toString();
		
		if(s.equals(reversed)) 
		{
			//System.out.println(s + " - It's a Palindrome");
			return true;
		} 
		else 
		{
			//System.out.println(s + " - It's Not Palindrome");
			return false;
		}
	}
	public static void main(String[] args) 
	{
		//String s = "amadamamalayalmMalayalaMasdf";
		
		String s = "amadamam";
		
		ArrayList<String> pelindromeList = new ArrayList<String>(); 
				
		
		for(int i = 0 ; i < s.length() ; i++)
		{
			char a1 = s.charAt(i);
			String test = a1+""; //a
			
			for(int j=i+1 ; j < s.length() ; j++)
			{
				char a2 = s.charAt(j);
				
				test = test + "" + a2;
				
				
				if(IsPelindrome(test))
				{
					pelindromeList.add(test);
				}				
			}
		}
		
		System.out.println("palindrome found in given string is:"+pelindromeList);
		
		int Length = 0;
		String LongestPelindrome = "";
		
		for(String pelindrome:pelindromeList) 
		{
			if( pelindrome.length() > Length)
			{
				Length = pelindrome.length();
				LongestPelindrome = pelindrome;
			}
		}
     System.out.println("Longest palindrome is :"+LongestPelindrome);
	}

}
