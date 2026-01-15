package MQ3_6810802;

//Kittiphon Maneetan
//6810802
//542

public class TestEmployee {

	public static void main(String[] args) {
		Employee em1 = new Employee();
		Employee em2 = new Employee(1001, "person one");
		Employee em3 = new Employee(1002, "person two", 1000);
		Employee em4 = new Employee(1003, "person three", 9000);
		
		em1.displayEmployee();
		em2.displayEmployee();
		em3.displayEmployee();
		em4.displayEmployee();
		
		Employee[] emArray = {em1,em2,em3,em4};
		double grandtotalSalary = 0;
		for (Employee em : emArray) {
			grandtotalSalary += em.getSalary(grandtotalSalary);
		}
		
		System.out.println("\n-----");
		System.out.println("The average Net Salaey of " + emArray.length + " person is : " + grandtotalSalary);
	}

}
