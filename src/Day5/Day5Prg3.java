package Day5;

public class Day5Prg3 {

	public static void main(String[] args) {

		MotorcycleDriver Mdriver = new MotorcycleDriver();

		Motorcycle m = new Motorcycle();
		m.start();
		m.drive();
		Mdriver.driveVehicle();
		m.stop();
		
		
		
		CarDriver Cdriver = new CarDriver();
		
		Car c = new Car();
		c.start();
		c.drive();
		Cdriver.driveVehicle();
		c.stop();
	
	}

}
