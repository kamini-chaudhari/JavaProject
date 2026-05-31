package Exam;

public class Prg62ReverseNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int[] array = {3,2,4,7,0,3,1,5,8, 4};
		int k = 3;
		int[] arr2 = new int[k];

		for(int i = 0 ; i < array.length ; i+=k ) 
		{

			for(int j = 0 ; j < k ; j++)
			{
				arr2[j] = array[i+j]; 
			}
			
			for(int j = k ; j > 0 ; j--)
			{
				array[i+j-1] = arr2[k-j];
			}
			if((i+k+1) > (array.length-1))
			{
				break;
			}
		}
		for (int i : array)
		{
			System.out.print(i+ " ");
		}
	}

}
