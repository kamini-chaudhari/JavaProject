package Day4;

public class Arryprg2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] arr = {10,22,53,34,75};
       int sum = arr[0];
       for(int num : arr) {
    	   if(num > sum) {
    	        sum = num;
       }	
    	   }

       System.out.println("Maximum element = " + sum);
	}
}
	
