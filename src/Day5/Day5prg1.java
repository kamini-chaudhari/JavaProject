package Day5;
import java.util.Scanner;

public class Day5prg1 {

	public static void main(String[] args) {
	
        Scanner sc = new Scanner(System.in);
        
        while (true) {
            try {
                System.out.print("Enter a number: ");
                int num = sc.nextInt();
                
                ValidateNumber.checkEven(num);
        
                System.out.println("you entered even number");
                break;
            }catch (OddNumberException e) {
                System.out.println(e.getMessage());
            }
                 
	}
        sc.close();
	}
	}
