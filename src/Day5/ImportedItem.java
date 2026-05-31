package Day5;

public class ImportedItem implements Taxable{

	@Override
	public double calculateTax(double price) {
		double taxRate = 0.3;
		double totalTax = price * taxRate;
		return totalTax;
	}

}
