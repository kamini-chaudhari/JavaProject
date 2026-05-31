package Exam;

import java.util.Scanner;

public class Prg13ReverseString {

	public static void main(String[] args) {

		String str ="Java Code";
        
		String reversed = new StringBuilder(str).reverse().toString();
     
        System.out.print("Reversed string: "+reversed);

	}

}
