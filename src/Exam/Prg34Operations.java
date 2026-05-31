package Exam;

public class Prg34Operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int dividend = 10;
		int divisor = 2;

		int sub = dividend;
		int count = 0;
		
		while(sub>0)
		{
			sub = sub + (-divisor);
			count++;
		}

		System.out.println(count);
		
		int x=4;
		int y=3;
		int sum = 0;
		
		for(int i=0;i<y;i++)
		{
			sum = sum+x;
		}
		
		System.out.println(sum);

		int x1 =5;
		int y1=2;
		
		System.out.println( x1 + (-y1) );
	}

}
