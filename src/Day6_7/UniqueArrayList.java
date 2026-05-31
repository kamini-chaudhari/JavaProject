package Day6_7;

import java.util.ArrayList;

public class UniqueArrayList {

	public static void main(String[] args) {

		ArrayList<Integer> list = new ArrayList<>();
        list.add(11);
        list.add(20);
        list.add(11);
        list.add(30);
        list.add(20);
        list.add(10);
        
        
        System.out.println("Unique Elements are :");
        for (int i = 0; i < list.size(); i++) {
            int count = 0;
            for (int j = 0; j < list.size(); j++) {
                if (list.get(i).equals(list.get(j))) {
                    count++;
                }
            }
            if (count == 1) {
                System.out.print(list.get(i) + " ");
            }
          } } }


