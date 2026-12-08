package Week2workshop;

class person{
	void displayInfo() {
		System.out.println("Ifo");
	}
}
class employee extends person {
	void dislpayRole() {
		System.out.println("Role");
		
	}
}
class manager extends employee{
	void displayDepartment() {
		System.out.println("It");
		
	}
}

public class Qno2 {
	public static void main(String[] args) {
		manager call = new manager();
		call.displayInfo();
		call.dislpayRole();
		call.displayDepartment();
		
	}

}
