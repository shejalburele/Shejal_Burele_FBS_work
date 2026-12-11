
class Employee {
	int id;
	String name;
	double salary;
	
	Employee() {
		this.id = 0;
		this.name = "NA";
		this.salary = 0;
	}

	Employee(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	int getId() {
		return id;
	}

	void setId(int id) {
		this.id = id;
	}

	String getName() {
		return name;
	}

	void setName(String name) {
		this.name = name;
	}

	double getSalary() {
		return salary;
	}

	void setSalary(double salary) {
		this.salary = salary;
	}
	
	double calSalary() {
		return this.salary;
	}
	
	void display() {
		System.out.println("id is: " + this.id);
		System.out.println("name is: " + this.name);
		System.out.println("salary is: " + this.salary);
	}
}

class Admin extends Employee{
	double allowance;

	Admin() {
		super();
		this.allowance = 0;
	}

	Admin(int id,String name,double salary,double allowance) {
		super(id,name,salary);
		this.allowance = allowance;
	}

	double getAllowance() {
		return allowance;
	}

	void setAllowance(double allowance) {
		this.allowance = allowance;
	}
	
	double calSalary() {
		return this.salary + this.allowance;
	}
	
	void display() {
		super.display();
		System.out.println("allowance is: " + this.allowance);
	}
}

class SalesManager extends Employee{
	double incentive;
	int target;
	
	SalesManager() {
		super();
		this.incentive = 0;
		this.target = 0;
	}

	SalesManager(int id,String name,double salary,double incentive, int target) {
		super(id,name,salary);
		this.incentive = incentive;
		this.target = target;
	}

	double getIncentive() {
		return incentive;
	}

	void setIncentive(double incentive) {
		this.incentive = incentive;
	}

	int getTarget() {
		return target;
	}

	void setTarget(int target) {
		this.target = target;
	}
	
	double calSalary() {
		return this.salary + this.incentive;
	}
	
	void display() {
		super.display();
		System.out.println("incentive is: " + this.incentive);
		System.out.println("target is: " + this.target);
	}
}

class HR extends Employee{
	double commission;

	HR() {
		super();
		this.commission = 0;
	}

	HR(int id,String name,double salary,double commission) {
		super(id,name,salary);
		this.commission = commission;
	}

	double getCommission() {
		return commission;
	}

	void setCommission(double commission) {
		this.commission = commission;
	}
	
	double calSalary() {
		return this.salary + this.commission;
	}
	
	void display() {
		super.display();
		System.out.println("commission is: " + this.commission);
	}
}

class Test1{
	public static void main(String[] args) {
		Employee e1=new Employee(101,"shejal",45000);
		e1.display();
		System.out.println(e1.calSalary());
		e1=new HR(2,"shreyas",15000,1000);
		e1.display();
		System.out.println(e1.calSalary());
		e1=new Admin(3,"aryan",15000,500);
		e1.display();
		System.out.println(e1.calSalary());
		e1=new SalesManager(133,"vanita",120000,3300,5);
		e1.display();
		System.out.println(e1.calSalary());
	}
}

