package Day5;

public class Classnotfound {

	public static void main(String[] args) throws ClassNotFoundException {

		try {
		Class.forName("Classnotavailable");	
		}
		catch(Exception E)
		{
			System.out.println(E);
		}
	}
}
