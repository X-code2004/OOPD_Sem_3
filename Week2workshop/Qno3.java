package Week2workshop;

class Animl {
	void sound () {
		System.out.println("Animal makes sound");
	}
}
class Dog extends Animl{
	@Override
	void sound() {
		System.out.println("Bark");
	}	
}
class Cat extends Animl{
	@Override
	void sound() {
		System.out.println("meow");
	}	
}
public class Qno3 {
	public static void main(String[] args) {
		Dog m1 = new Dog();
		Cat m2 = new Cat();
		m1.sound();
		m2.sound();		
	}
}
