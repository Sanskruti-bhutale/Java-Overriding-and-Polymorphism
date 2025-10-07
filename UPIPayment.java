package sans.com.overriding;

public class UPIPayment extends Payment {
	@Override
	public void makePayment(double amount) {
		System.out.println("Paid  ₹"+amount+" using UPI");
	}
}
