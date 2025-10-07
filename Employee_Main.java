package sans.com.overriding;

public class Employee_Main {

	public static void main(String[] args) {
		Employee [] employee= {new PartTimeEmployee() , new FullTimeEmployee(), new Intern()};
		
		for(Employee e:employee) {
			if(e instanceof FullTimeEmployee) {
				System.out.println("Full-time salary: "+e.calculateSalary());
			}else if( e instanceof PartTimeEmployee) {
				System.out.println("Part-time salary: "+e.calculateSalary());
			}else {
				System.out.println("Intern salary: "+e.calculateSalary());
			}
		}

	}

}
