package Day6_7;
import java.util.ArrayList;
import java.util.List;
public class RemoveOccurance {


	public static void removeAllOccurrences(List<Integer> list1, int value) {
        
        for (int i = 0; i < list1.size(); i++) {
            if (list1.get(i) == value) {
                list1.remove(i);
                i--; // adjust index after removal
            }
        }
	}
		
	public static void main(String[] args) {

		List<Integer> list1 = new ArrayList<>();
		list1.add(10);
		list1.add(20);
		list1.add(10);
		list1.add(30);
		list1.add(10);
		removeAllOccurrences(list1, 10);

		System.out.println("After Removing Element "+list1);
		   }
   }

