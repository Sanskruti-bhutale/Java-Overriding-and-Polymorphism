package sans.com.overriding;

public class DebitCardPayment extends Payment {
	@Override
	public void makePayment(double amount) {
		System.out.println("Paid ₹"+amount+" using Debit Card");
	}

}
