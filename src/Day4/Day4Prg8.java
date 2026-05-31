package Day4;

public class Day4Prg8 {

	public static void main(String[] args) {

		int[] arr = {3, 8, 5, 12, 7, 6, 4};
		System.out.println("Array beforemoving even numbers:");
			for (int j : arr)
			{
				System.out.print(j+ " ");
			}
			System.out.println();


        int left = 0;
        
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 0) {
                int temp = arr[left];
                arr[left] = arr[i];
                arr[i] = temp;
                left++;
            }
        }
        System.out.println("Array after moving even numbers first:");
        for (int num : arr) {
            System.out.print(num + " ");
	}

}
}