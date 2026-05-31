
//WJP to merge two sorted array.(Do not use third array)	
//array1[10] = 1,2,4,6,9,10		array2[4] =  3, 5,7,8	
//After merge :  array1[10] = 1,2,3,4,5,6,7,8,9,10
package Exam;

public class Prg26MergeSortedArray {


	public static void main(String[] args) {
		int[] a = new int[10];
		a[0] = 1;
		a[1] = 2;
		a[2] = 4;
		a[3] = 6;
		a[4] = 9;
		a[5] = 10;
		
		//a[6] = 
		int[] b = {3,5,7,8};

		for(int i = 0 ; i < b.length ; i++) //array b loop
		{
			for (int j = 0 ; j < a.length; j++) // array a loop
			{
				if(b[i] < a[j])
				{
					//System.out.println((a.length-1));
					for(int k = (a.length-1); k >= j ; k--) 
					{
						a[k] = a[k-1]; 
 						//a[9] = a[8]
					}
										
					a[j]=b[i]; 
					
					break;
				}				
			}
		}
		
		for (int i:a)
		{
			System.out.print(i + " ");
		}

	}

}
