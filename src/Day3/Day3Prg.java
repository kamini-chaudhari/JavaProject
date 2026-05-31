
package Day3;
import java.util.Scanner;
public class Day3Prg {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
		System.out.print("Enter a number: ");
        int num = sc.nextInt();
        
        switch (num) {
        case 1:
        	String str = "banana";
        	String result = str.replaceAll("[an]", "");
        	System.out.println(result);
            break;

        case 2:
        	String str1 = "Java is easy";
        	String result1 = str1.replace(" ", "");
        	System.out.println(result1);
            break;
            
        case 3:
        	String str2 = "java is very easy";
            String[] words = str2.split(" ");

            StringBuilder sb = new StringBuilder();
            for (String word : words) {
                if (!word.isEmpty()) {
                    sb.append(Character.toUpperCase(word.charAt(0)))
                      .append(word.substring(1))
                      .append(" ");
                    
                }
            }
              
            System.out.println(sb.toString().trim());
            break;

        case 4:
        	String str4 = "knc";
            int n = str4.length();

            for (int i = 0; i < n; i++) {
                for (int j = i + 1; j <= n; j++) {
                    System.out.println(str4.substring(i, j));
                    
                }
            }
           break; 
        }
        
	  }

   }
