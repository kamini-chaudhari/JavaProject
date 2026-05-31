package Day6_7;
import java.util.ArrayList;

public class ArraylLstComp {

	public static void main(String[] args) {
    
		ArrayList<String> list1 = new ArrayList<>();
        list1.add("Milpitas");
        list1.add("California");
        list1.add("United States");
        list1.add("PINCode");

        ArrayList<String> list2 = new ArrayList<>();
        list2.add("Milpitas");
        list2.add("California");
        list2.add("United States");
        list2.add("PINCode");


        if (list1.equals(list2)) {
            System.out.println("Both ArrayLists are equal");
        } else {
            System.out.println("ArrayLists are not equal");	
	}}}
