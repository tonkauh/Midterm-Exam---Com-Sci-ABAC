package MQ3_6810802;

//Kittiphon Maneetan
//6810802
//542

public class Employee {
	private int id;
	private double salary;
	private String name;
	
	public Employee() {
		id = 0;
		name = "Unknown";
		salary = 0.0;		
	}
	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}
	public Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary; 
	}
	public void displayEmployee() {
		System.out.println("Employee Id: " + getId(id));
		System.out.println("Employee Name: " + getName(name));
		System.out.println("Employee Salary: " + getSalary(salary));
	}
	public int getId(int id) {
		return id; 
	}
	public double getSalary(double salary) {
		return salary;
	}
	public String getName(String name) {
		return name;
	}
	public void setId(int id) {
		this.id = id; 
	}
	public void setSalary(double salary) {
		this.salary = salary;
	}
	public void setName(String name) {
		this.name = name;
	}
	
}