package Day6_7;

import java.util.ArrayList;

public class DuplicateRemoval {

	public static ArrayList<Integer> removeDuplicates(ArrayList<Integer> list) {

        ArrayList<Integer> uniqueList = new ArrayList<>();

        for (Integer element : list) {
            if (!uniqueList.contains(element)) {
                uniqueList.add(element);
            }
        }
        return uniqueList;
    }
	public static void main(String[] args) {
		
		ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(11);
        numbers.add(20);
        numbers.add(10);
        numbers.add(11);
        numbers.add(10);

        ArrayList<Integer> result = removeDuplicates(numbers);

        System.out.println("After removing duplicates: " + result);
	}

}
