package sans.com.overriding;

public class Bike extends Vehicle {
	@Override
	public void speed() {
		System.out.println("Bike speed: 40 km/h");
	}

}
