package Exam;

import java.util.Scanner;
public class Prg3SortArray {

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
		for (int i=0;i<n-1;i++) 
		{

			int temp = arr[i];
			int index = i;

			for (int j=i+1;j<n;j++) 
			{
				if (temp > arr[j]) 
				{
					temp = arr[j];
					index = j;
				}
			}
			
						
			arr[index] = arr[i];
			arr[i] = temp;
		}
		System.out.println("After Sorting Array :");
		for(int i:arr)
		{
			System.out.print(i+" ");
		}
	S.close();
	}

}
