
//WJP to differentiate input as string, int or bool

package Exam;

import java.util.Scanner;
public class Prg23 {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);
        System.out.print("Enter your input :");
        String str = sc.nextLine();
     
        if (str.equalsIgnoreCase("true") || str.equalsIgnoreCase("false")) {
            System.out.println("Input is Boolean");
        }
      
        else if (str.matches("-?\\d+")) {
            System.out.println("Input is Integer");
        }
        
        else {
            System.out.println("Input is String");
        }

        sc.close();
                      
	}

	 
}
