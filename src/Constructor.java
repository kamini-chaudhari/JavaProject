
public class Constructor {

   
    public void Display() {
    	String Name = "k";
    	int RollNo = 5;
    	System.out.println("Student Details are:"+Name+RollNo);
    }
   public void Display1(int X,String NM) {
	   
	    System.out.println("Stdent details with parameterized constructor"+X+NM);
   };
   
public static void main(String[] args) {
	Constructor obj = new Constructor();
    obj.Display();	;
    obj.Display1(7,"pink");   
	}

}
