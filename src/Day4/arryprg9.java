package Day4;

public class arryprg9 {
	public static void main(String[] args) {
		// TODO Auto-generated method stub
       int[] arr = {10,22,53,34,75};
       int sum=0;
        for(int i=0;i<=arr.length-1;i++)
        {
        	sum=sum+arr[i];
        }
	System.out.println("Final summation ="+sum);
	
	    for(int j=0;j<=arr.length-1;j++) {
	    	arr[j]+=sum;
	    }
	    System.out.println("Modified array:");
        for(int num : arr) {
            System.out.print(num + " ");
	}
}
}