package Day5;

public class Day5prg2 {

	public static void main(String[] args) {
		ImportedItem i = new ImportedItem();
		double m =i.calculateTax(100);
		System.out.println("Imported Tax :"+m);
		SalesItem S = new SalesItem();
		double s =S.calculateTax(100);
		System.out.println("Sales Tax :"+s);
	}

}
