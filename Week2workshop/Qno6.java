package Week2workshop;

class vehicles{
	void starts() {
		System.out.println("Vehicle is starting...");
		
	}
}
class carss extends vehicles {
	@Override
	void starts() {
		super.starts();
		System.out.println("car is starting");
		
	}
}

public class Qno6 {
	 public static void main(String[] args) {
		 carss c = new carss();
		 c.starts();
	 }

}
