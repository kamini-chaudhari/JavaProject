package Day6_7;

import java.util.ArrayList;

public class CombineArray {
	
	public static int[] mergeUnique(int[] a, int[] b) {

        ArrayList<Integer> temp = new ArrayList<>();

        // add elements from first array
        for (int i = 0; i < a.length; i++) {
            if (!temp.contains(a[i])) {
                temp.add(a[i]);
            }
        }
        // add elements from second array
        for (int i = 0; i < b.length; i++) {
            if (!temp.contains(b[i])) {
                temp.add(b[i]);
            }
        }
        int[] result = new int[temp.size()];
        for (int i = 0; i < temp.size(); i++) {
            result[i] = temp.get(i);
        }

        return result;
    }
       public static void main(String[] args) {
		
		int[] arr1 = {1, 2, 3, 4};
        int[] arr2 = {3, 4, 5, 6};

        int[] merged = mergeUnique(arr1, arr2);

        for (int num : merged) {
            System.out.print(num + " ");
        }
    }
}
