package sans.com.overriding;

public class Car extends Vehicle {
	@Override
	public void speed() {
		System.out.println("Car speed: 120 km/h");
	}

}
