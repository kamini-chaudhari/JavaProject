package Day6_7;
import java.util.ArrayList;
import java.util.Iterator;

public class Arraylist {
    public static void main(String[] args) {
    	ArrayList<Integer> Array = new ArrayList<>();
    	   Array.add(11);
    	   Array.add(12);
    	   Array.add(13);
    	   Array.add(14);
    	   Array.add(15);
    	   
    	   System.out.println(Array);
    	   
       Iterator<Integer>it = Array.iterator();
       while(it.hasNext())
       {
    	   System.out.println(it.next());
       }
    
     }
	}
