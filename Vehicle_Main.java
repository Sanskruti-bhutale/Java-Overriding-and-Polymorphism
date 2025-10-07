package sans.com.overriding;

public class Vehicle_Main {

	public static void main(String[] args) {
//		Vehicle vehicle;
//		vehicle= new Bike();
//		vehicle.speed();
//		vehicle = new Car();
//		vehicle.speed();

		Vehicle[] vehicle = { new Bike(), new Car() };
		for (Vehicle v : vehicle) {
			v.speed();
		}

	}

}
