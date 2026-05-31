package Day5;

public class SalesItem implements Taxable{

	@Override
	public double calculateTax(double price) {
		double Salesrate = 0.2;
		double total = Salesrate*price;
		return total;
	}


}
