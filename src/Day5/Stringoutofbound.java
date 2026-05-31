package Day5;

public class Stringoutofbound {
	public static void main(String[] args) {
	    String str = "1234";
	   
	    try {
	    for(int j=0;j<str.length();j++)
	    {
	    	System.out.println(str.charAt(5));
	    }
	    }
	    catch(Exception E)
	    {
	    	System.out.println(E);
	    }
		}
}
