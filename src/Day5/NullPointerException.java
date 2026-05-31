package Day5;

public class NullPointerException {

		public static void main(String[] args) {
		    String str=null;
		   
		    try {
		    for(int j=0;j<str.length();j++)
		    {
		    	System.out.println(str.charAt(5));
		    }
		    }
		    catch(Exception e) {
		    	System.out.println(e);
		    }
			}
    }
	

