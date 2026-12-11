
class Student {
	int frn;
	String name;
	double distanceCovered;
	static int count;
	
	Student() {
		this.frn = 0;
		this.name = "NA";
		this.distanceCovered = 0;
	}


	Student(int frn, String name, double distanceCovered) {
		count++;
		this.frn = frn;
		this.name = name;
		this.distanceCovered = distanceCovered;
		System.out.println("Student parameterized constructor");
	}
	
	static int getCount() {
		return count;
	}
	
	static void setCount(int c) {
		count=c;
	}
	
	int getFrn() {
		return frn;
	}


	void setFrn(int frn) {
		this.frn = frn;
	}


	String getName() {
		return name;
	}


	void setName(String name) {
		this.name = name;
	}


	double getDistanceCovered() {
		return distanceCovered;
	}


	void setDistanceCovered(double distanceCovered) {
		this.distanceCovered = distanceCovered;
	}
	
	void perform() {
		System.out.println("studies");
	}
	
	void display() {
		System.out.println("frn is: " + this.frn);
		System.out.println("name is: " + this.name);
		System.out.println("distance is: " + this.distanceCovered);
	}
	
}

class PlacedStudent extends Student{
	String companyName;
	String designation;
	
	PlacedStudent() {
		super();
		this.companyName = "NA";
		this.designation = "NA";
	}
	
	PlacedStudent(int frn, String name, double distanceCovered, String companyName, String designation) {
		super(frn,name,distanceCovered);
		this.companyName = companyName;
		this.designation = designation;
		System.out.println("PlacedStudent parameterized constructor");
	}

	String getCompanyName() {
		return companyName;
	}

	void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	String getDesignation() {
		return designation;
	}

	void setDesignation(String designation) {
		this.designation = designation;
	}
	
	void perform() {
		System.out.println("work in company");
	}
	
	void display() {
		super.display();
		System.out.println("company name is: " + this.companyName);
		System.out.println("designation is: " + this.designation);
	}
}

class Test5{
	public static void main(String[] args) {
		Student s1=new Student(101,"Shejal",600);
		s1.display();
		s1.perform();
		s1=new Student(103,"shreyas",800);
		s1.display();
		s1.perform();
		s1=new PlacedStudent(102,"Aryan",700,"infosys","java dev");
		s1.display();
		s1.perform();
		
	}
}