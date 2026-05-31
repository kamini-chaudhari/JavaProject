package Day4;

public class MultiDimArray {

	public static void main(String[] args) {
		int[][] myNumbers = { {1, 2, 3, 4}, {5, 6, 7} };
		System.out.println("Lenght:"+myNumbers.length);
		for (int i = 0; i < myNumbers.length; ++i) {
            System.out.println("value of i is:"+i);
            for (int j = 0; j < myNumbers[i].length; ++j) {
                System.out.println("VALUE OF I IN A LOOP:"+"["+i+"]"+"["+j+"]");
                System.out.println(myNumbers[i][j]);
            }
        }
	}

}
