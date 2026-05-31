package Day2;

public class MethodOverloading1 {

	static void largest(int a, int b, int c) {

        int largest, secondLargest, thirdLargest;

        if (a >= b && a >= c) {
            largest = a;
            if (b >= c) {
                secondLargest = b;
                thirdLargest = c;
            } else {
                secondLargest = c;
                thirdLargest = b;
            }
        } 
        else if (b >= a && b >= c) {
            largest = b;
            if (a >= c) {
                secondLargest = a;
                thirdLargest = c;
            } else {
                secondLargest = c;
                thirdLargest = a;
            }
        } 
        else {
            largest = c;
            if (a >= b) {
                secondLargest = a;
                thirdLargest = b;
            } else {
                secondLargest = b;
                thirdLargest = a;
            }
        }

        System.out.println("Largest: " + largest);
        System.out.println("Second Largest: " + secondLargest);
        System.out.println("Third Largest: " + thirdLargest);
    }
	
	
	public static void main(String[] args) {
		int a = 1290;
        int b = 2400;
        int c = 1670;
        largest(a, b, c);
	}
}
