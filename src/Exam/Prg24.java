package Exam;

public class Prg24 {

	public static void main(String[] args) {

		int N=9;
		int sum;
		
		
		for (int i = 1;i<N;i++)
		{
			sum = i; 
				
		     for (int j = i+1; j<N; j++) 
		     {
		    	sum =sum+j;
		    		
		    	if(sum == N)
		    	{
		    		for(int k=i; k <= j ; k++)
		    		{
		    			System.out.print(" " + k);
		    		}
		    		System.out.println();
		    		break;
		    	}
		    	
		    	if (sum > N)
		    		break;
		     }
		}
	}

}
