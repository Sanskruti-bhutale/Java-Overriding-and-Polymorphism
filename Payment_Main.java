package sans.com.overriding;

public class Payment_Main {

	public static void main(String[] args) {
		Payment []payment= {new CreditCardPayment(),new DebitCardPayment(),new UPIPayment()};
		for(Payment p:payment) {
			if(p instanceof CreditCardPayment) {
			p.makePayment(1000);
			}else if(p instanceof DebitCardPayment) {
				p.makePayment(2000);
			}else {
				p.makePayment(5000);
			}
		}
	}

}
