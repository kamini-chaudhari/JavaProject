package Exam;

public class Prg32 {

	public static void main(String[] args) {
		int[] a = new int[10];
		a[0] = 10;
		a[1] = 20;
		a[2] = 40;
		a[3] = 60;
		a[4] = 90;
		a[5] = 100;
		
		int[] b = {20,30,50,70,80};
		
		System.out.println("Merged Array is :");

		for(int i = 0 ; i < b.length ; i++) 
		{
			for (int j = 0 ; j < a.length; j++) 
			{
				if(b[i] < a[j])
				{
					for(int k = (a.length-1); k >= j ; k--) 
					{
						a[k] = a[k-1]; 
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


