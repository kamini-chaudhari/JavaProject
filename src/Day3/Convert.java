package Day3;
import java.util.Arrays;

public class Convert {

		     public static void main(String[] args) {
		    	 int[] arr = {10, 20, 30, 40};
		    	 String result1 = "456";
		    	 int num = 123;
		    	 
		    	 //Convert Array into string
                 String result = Arrays.toString(arr);
		         System.out.println(result);
		         
		         //Convert string into integer
		        Integer numObj = Integer.valueOf(result1);
		        System.out.println(numObj);
		        
		        //Convert integer into string
		        String s = String.valueOf(num);
		        System.out.println(s);
		        
		        //convert string to char array
		        String str = "Hello";
		        char[] ch = str.toCharArray();

		        for(char c : ch) {
		            System.out.print(c + " ");
		        }
	            System.out.println();
		       //check if two strings are the same ignoring their cases.
		        String s1 = "Java";
		        String s2 = "java";

		        if (s1.equalsIgnoreCase(s2)) {
		            System.out.println("Strings are same");
		        } else {
		            System.out.println("Strings are not same");
		        }
		     }
		}


