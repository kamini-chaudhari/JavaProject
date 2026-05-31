package Exam;

import java.util.Scanner;
import java.util.ArrayList;

public class Prg5UniqueOccurance {

	public static void main(String[] args) {

		Scanner S = new Scanner(System.in);
		System.out.println("Enter Size for an Array :");
		
		int n = S.nextInt();
		int[]arr = new int [n];

		for (int i = 0; i < n; i++) 
		{
			arr[i] = S.nextInt();
		}

		System.out.println("Array elements are :");

		for(int i:arr)
		{

			System.out.print(i+" ");
		}
		
		System.out.println("");

		ArrayList<Integer> duplicate = new ArrayList<>();
		ArrayList<Integer> unique = new ArrayList<>();
		
		for(int i=0;i<n-1;i++) 
		{
			for(int j=i+1;j<n;j++)

			{
				if(arr[i]==arr[j]) 
				{
					duplicate.add(arr[i]);
				}
			}
			
			if(duplicate.contains(arr[i]) == false)
			{
				unique.add(arr[i]);
			}
			
		}
		
		System.out.println("duplicate:");
		System.out.println(duplicate);
		
		System.out.println("unique:");
		System.out.println(unique);
		
	S.close()	;
	}
}