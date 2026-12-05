
class Employee {
	String employeeName;
	double basicSalary;
	static double bonusRate=5;
	Employee(String employeeName, double basicSalary) {
		this.employeeName = employeeName;
		this.basicSalary = basicSalary;
	}
	
	String getEmployeeName() {
		return employeeName;
	}
	void setEmployeeName(String employeeName) {
		this.employeeName = employeeName;
	}
	double getBasicSalary() {
		return basicSalary;
	}
	void setBasicSalary(double basicSalary) {
		this.basicSalary = basicSalary;
	}
	static double getBonusRate() {
		return bonusRate;
	}
	static void setBonusRate(double rate) {
		bonusRate = rate;
	}
	
	void display() {
		System.out.println("Employee Name is: " + this.employeeName);
		System.out.println("basic salary is: " + this.basicSalary);
		System.out.println("bonus rate is: " + bonusRate);
	}
	
	void totalSalary() {
		double salary=getBasicSalary() + (getBasicSalary() * getBonusRate() /100 );
		System.out.println("total Salary is: " + salary);
	}
	
}

class Test2{
	public static void main(String[] args) {
		Employee e1=new Employee("shejal",55000);
		Employee e2=new Employee("shreyas",50000);
		Employee.setBonusRate(8);
		e1.display();
		e2.display();
		e1.totalSalary();
		
	}
	
}
