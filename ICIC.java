package sans.com.overriding;

public class ICIC extends Bank {
	@Override
	public double getInterestRate() {
		return 7.0;
	}
}
