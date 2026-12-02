class Bank{
	void approvedLoan(Employee e){
	double salary=e.getSalary();
	if(salary<400000){
		System.out.println("no loan approved");
	}
	else if(salary>=400000 && salary<=600000)
	{
		System.out.println("400000 rupees of loan approved");
	}
	else if(salary>=600000 && salary<=1000000)
	{
		System.out.println("500000 rupees of loan approved");
	}
	else if(salary>=1000000 && salary<=1200000)
	{
		System.out.println("600000 rupees of loan approved");
	}
	else
	{
		System.out.println("700000 rupees of loan approved");
	}
}


	void approvedLoan(Student s){
	double percentage=s.getPercentage();
	if(percentage>80){
		System.out.println("200000 rupees of loan approved");
	}
	else if(percentage>60 && percentage<=80){
		System.out.println("100000 rupees of loan approved");
	}
	else if(percentage>40 && percentage<=60){
		System.out.println("50000 rupees of loan approved");
	}
	else{
		System.out.println("No loan approved");
	}
}

}

class Employee{
	int id;
	double salary;

	Employee(){
		this.id=1;
		this.salary=30000;
	}

	Employee(int i,double s){
		this.id=i;
		this.salary=s;
	}

	void setId(int i){
		this.id=i;
	}

	void setSalary(double s){
		this.salary=s;
	}

	int getId(){
		return this.id;
	}

	double getSalary(){
		return this.salary;
	}

	void display(){
		System.out.println("Id is: "+this.id);
		System.out.println("Salary is: "+this.salary);
	}
}

class Student{
	int rollNo;
	double percentage;
	
	Student(){
		this.rollNo=21;
		this.percentage=80;
	}

	Student(int r,double p){
		this.rollNo=r;
		this.percentage=p;
	}

	void setRollNo(int r){
		this.rollNo=r;
	}

	void setPercentage(double p){
		this.percentage=p;
	}

	int getRollNo(){
		return this.rollNo;
	}

	double getPercentage(){
		return this.percentage;
	}

	void display(){
		System.out.println("Roll.No is: "+this.rollNo);
		System.out.println("percentage is: "+this.percentage);
	}
}

class Test{
	public static void main(String[] args){
	Bank b=new Bank();
	Employee e=new Employee(1,1600000);
	b.approvedLoan(e);
	Student s=new Student(04,60);
	b.approvedLoan(s);
	}
}
		
