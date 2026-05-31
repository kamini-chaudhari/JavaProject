package Day1;

public class MaxNumber {

	public static void main(String[] args) {
		
		int a = 1290;
        int b = 2400;
        int c = 1670;

        int largest, secondLargest, thirdLargest;
     // Find largest, second largest, third largest
        if(a >= b && a >= c) {
            largest = a;
            if(b >= c) {
                secondLargest = b;
                thirdLargest = c;
            } else {
                secondLargest = c;
                thirdLargest = b;
            }
        } 
        else if(b >= a && b >= c) {
            largest = b;
            if(a >= c) {
                secondLargest = a;
                thirdLargest = c;
            } else {
                secondLargest = c;
                thirdLargest = a;
                
            }
        } 
        else {
            largest = c;
            if(a >= b) {
                secondLargest = a;
                thirdLargest = b;
            } else {
                secondLargest = b;
                thirdLargest = a;
            }
        }
        System.out.println("Largest number: " + largest);
        System.out.println("Second largest number: " + secondLargest);
        System.out.println("Third largest number: " + thirdLargest);
    }
}