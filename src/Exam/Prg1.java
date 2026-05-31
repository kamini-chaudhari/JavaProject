
//Q1Consider there is a 3 Boolean variable called a, b, c. Check if at least two out of three Booleans are true    


package Exam;

public class Prg1 {

	public static void main(String[] args) {
     
		boolean a =false;
		boolean b =true;
		boolean c=true;
		
		if ((a && b) || (a && c) || (b && c)) {
			
			System.out.println("Two boolean out of three are true");
			}
		else {
			System.out.println("They are not true");
		}
			
	}

}
