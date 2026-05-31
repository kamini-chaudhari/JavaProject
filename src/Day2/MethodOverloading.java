package Day2;

public class MethodOverloading {
	
	
	static double Area(double a) {
		return 3.14*a*a;		
}
	static double Triangle(int a,int b) {
		return (0.5*a*b);
	}
	
	public static void main(String[] args) {
		double A=Area(3);
		Double B=Triangle(5,3);
		System.out.println("Area for Circle is :"+A);
		System.out.println ("Area for Triangle is :"+B);
		
	}
    
}
