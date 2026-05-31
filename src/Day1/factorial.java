package Day1;

public class factorial {

	public static void main(String[] args) {
      int n = 5;
      int i;
      int sum=1;
     
      for (i=1; i<=5; i++)
      {
    	 System.out.println(sum + " * " + i);
    	 sum = sum*i;
      }
      System.out.println("Factorial Value " + sum);
	}

}
