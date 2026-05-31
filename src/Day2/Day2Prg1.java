package Day2;

public class Day2Prg1 {

	public static void main(String[] args) {
		int a=9;
		int sum;
		
		
		for (int i = 1;i<a;i++)
		{
			sum = i; 
				
		     for (int j = i+1; j<a ; j++) 
		     {
		    	sum =sum+j;
		    		
		    	if(sum == a)
		    	{
		    		for(int k=i; k <= j ; k++)
		    		{
		    			System.out.print(" " + k);
		    		}
		    		System.out.println();
		    		break;
		    	}
		    	
		    	if (sum > a)
		    		break;
		     }
		}
	}
}
