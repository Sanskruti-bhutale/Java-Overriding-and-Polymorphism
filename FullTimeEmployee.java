package sans.com.overriding;

public class FullTimeEmployee extends Employee {
	@Override
	public double calculateSalary() {
		return 50000;
	}

}
