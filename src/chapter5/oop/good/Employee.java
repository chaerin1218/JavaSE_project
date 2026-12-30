package chapter5.oop.good;

/*
 * Employee emp = new Employee(); (x)
 * Employee mgr = new Manager(); (o)
 */
public abstract class Employee {

	private String name;
	protected double salary;

	public Employee() {
		super();
	}

	public Employee(String name, double salary) {
		super();
		this.name = name;
		this.salary = salary;
	}

	public String getName() {
		return this.name;
	}
	//concreate method
	public double getSalary() {
		return this.salary;
	}
	//abstract method
	public abstract void manageSalary (double rate);

}