package sans.com.overriding;

public class Animal_Main {

	public static void main(String[] args) {
//		Animal animal;
//		animal= new Dog();
//		animal.makeSound();
//		
//		animal=new Cat();
//		animal.makeSound();
		Animal[] animals = { new Dog(), new Cat() };

		for (Animal a : animals) {
			a.makeSound();
		}

	}

}
