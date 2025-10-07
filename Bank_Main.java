package sans.com.overriding;

public class Bank_Main {

	public static void main(String[] args) {
		Bank[] bank = { new SBI(), new HDFC(), new ICIC() };
		for (Bank b : bank) {
			if (b instanceof SBI) {
				System.out.println("SBI Interest Rate: " + b.getInterestRate()+"%");
			} else if (b instanceof HDFC) {
				System.out.println("HDFC Interest Rate: " + b.getInterestRate()+"%");
			} else {
				System.out.println("ICIC Interest Rate: " + b.getInterestRate()+"%");
			}
		}

	}

}
