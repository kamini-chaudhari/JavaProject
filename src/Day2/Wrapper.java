package Day2;

public class Wrapper {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Convert String to int
        String s = "123";
        int num = Integer.parseInt(s);
        System.out.println("String to int: " + num);
        
        //Convert int to Integer
        int a = 50;
        Integer intObj = Integer.valueOf(a);
        System.out.println("int to Integer: " + intObj);
        
     // ️Convert Integer to float
        Integer iObj = 25;
        float f = iObj.floatValue();
        System.out.println("Integer to float: " + f);
        
     // ️Convert int to String
        int x = 100;
        String str = Integer.toString(x);
        System.out.println("int to String: " + str);
        
     // Find max of two numbers
        int m = 16;
        int n = 65;
        int max = Integer.max(m, n);
        System.out.println("Max of two numbers: " + max);
        
     // Find min of two float numbers
        float f1 = 24.5f;
        float f2 = 5.3f;
        float min = Float.min(f1, f2);
        System.out.println("Min of two float numbers: " + min);
	}

}
