package Day4;

public class palindromePrg1 {
	public static void main(String[] args) {
		String str = "madam";
		String reversed = new StringBuilder(str).reverse().toString();
     
		if(str.equals(reversed)) {
		    System.out.println("It's a Palindrome");
		} else {
		    System.out.println("It's Not Palindrome");
		}
}
}