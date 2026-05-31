package Day1;

import java.util.Scanner;

public class ReverseNumOrString {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);

		System.out.println("Do you want to reverse a number or a string?");
        System.out.println("Enter 1 for Number");
        System.out.println("Enter 2 for String");
        int choice = sc.nextInt();
        sc.nextLine();
        
        if (choice == 1) {
            // Reverse Number
            System.out.print("Enter a number: ");
            int num = sc.nextInt();
            int rev = 0;
            for (; num > 0; num = num / 10) {
                int digit = num % 10;
                rev = rev * 10 + digit;
            }

            System.out.println("Reversed Number: " + rev);
        } else if (choice == 2) {
            // Reverse String
            System.out.print("Enter a string: ");
            String str = sc.nextLine();
            String revStr = "";

            for (int i = str.length() - 1; i >= 0; i--) {
                revStr = revStr + str.charAt(i);
            }

            System.out.println("Reversed String: " + revStr);

        } else {
            System.out.println("Invalid choice");
        }
        
        sc.close();
		
	}

}
