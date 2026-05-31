package Exam;

import java.util.ArrayList;
import java.util.HashMap;


public class Prg5UniqueOccrunceArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		int[]arr = {1,2,3,5,1,6,2,9,2,4,9,0};


		for(int i:arr)
		{

			System.out.print(i+" ");
		}
		
		System.out.println("");

		HashMap<Integer, Integer> NumberCount = new HashMap<Integer, Integer>();
		
		for(int i=0;i<arr.length;i++) 
		{
			if(!NumberCount.containsKey(arr[i]))
			{
				NumberCount.put(arr[i],1);
			}
			else
			{
				int counter = NumberCount.get(arr[i]);
				counter = counter+1;
				NumberCount.put(arr[i], counter);
			}
		}
		
		System.out.println(" Print Unique Number ");
		for(Integer key : NumberCount.keySet()) 
		{
			if (NumberCount.get(key) == 1) 
			{
				System.out.print(key + " ");
			}
		}
		System.out.println("");
		System.out.println(" Print Duplicate Number and Occurance");
		for(Integer key : NumberCount.keySet()) 
		{
			if (NumberCount.get(key) != 1) 
			{
				System.out.println(key + " " + NumberCount.get(key));
			}
		}

		
	}

}
