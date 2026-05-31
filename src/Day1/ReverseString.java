package Day1;

public class ReverseString {
	

	public static void main(String[] args) {
    
		String st1 = "HELLO";
	    int ln = st1.length();
	    System.out.println("String Length is"+ln);
	    
	    for(int i=ln-1;i>=0;i--)
		{
            System.out.print(st1.charAt(i));

		}

	}

}
