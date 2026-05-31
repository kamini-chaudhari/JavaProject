
package Exam;
import java.util.Scanner;

public class Factorial {

	public static void main(String[] args) {
          int Factorial = 1;
		 Scanner S = new Scanner(System.in);
		 System.out.println("Enter Number for factorial :");
		 int num = S.nextInt();
		 for(int i=1;i<=num;i++) {
		 
			  System.out.println(Factorial + "*" + i);
			  Factorial = Factorial*i;
	 
		 }
		 System.out.println("Factorial for the Given Number is :"+Factorial);
		 S.close();
	}
}
