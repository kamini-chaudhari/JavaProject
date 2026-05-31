package Exam;

import java.util.ArrayList;

public class Prg15UniqueString {

	public static void main(String[] args) {

		String str ="Java Code is Java only";
		String[] Words = str.split(" ");
		ArrayList<String> Duplicate = new ArrayList<String>();
		ArrayList<String> Unique = new ArrayList<String>();

		for(int i = 0 ; i<Words.length ; i++)
		{
			System.out.print(Words[i]+" ");
		}

		System.out.println("");

		for(int i=0;i<Words.length;i++)
		{
			for(int j=i+1;j<Words.length;j++) 
			{
				if(Words[i].equals(Words[j])) 
				{
					Duplicate.add(Words[i]);
				}
			}

			if(!Duplicate.contains(Words[i]))
			{
				Unique.add(Words[i]);
			}

		}
		 System.out.println("Unque words are :"+Unique);
	}

}
