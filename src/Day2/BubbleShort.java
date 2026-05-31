package Day2;

public class BubbleShort {

	public static void main(String[] args) {
     
        int[] arr = {5, 3, 8, 4, 2};
        
        System.out.println("Array before Sorting is :");
        for (int num1 : arr) {
            System.out.print(num1 + " ");
            
        }
        System.out.println();
		for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {

                if (arr[j] > arr[j + 1]) {
                    
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }

        System.out.println("An Array after Sorting is:");
        for (int num : arr) {
            System.out.print(num + " ");
        }
	}

}
