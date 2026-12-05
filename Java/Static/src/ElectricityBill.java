
class ElectricityBill {
	static double electricityRateperUnit=12;
	String customerName;
	int numberOfUnits;
	
	ElectricityBill(String customerName, int numberOfUnits) {
		this.customerName = customerName;
		this.numberOfUnits = numberOfUnits;
	}

	static double getElectricityRateperUnit() {
		return electricityRateperUnit;
	}

	static void setElectricityRateperUnit(double rate) {
		electricityRateperUnit = rate;
	}

	String getCustomerName() {
		return customerName;
	}

	void setCustomerName(String customerName) {
		this.customerName = customerName;
	}

	int getNumberOfUnits() {
		return numberOfUnits;
	}

	void setNumberOfUnits(int numberOfUnits) {
		this.numberOfUnits = numberOfUnits;
	}
	
	void display() {
		System.out.println("Electricity rate per unit is: " + electricityRateperUnit);
		System.out.println("Customer name is: " + this.customerName);
		System.out.println("Number of units is: " + this.numberOfUnits);
	}
	
	double calculateBillAmount() {
		double billAmount=getNumberOfUnits() * getElectricityRateperUnit();
		return billAmount;

	}
	
}

class Test1{
	public static void main(String[] args) {
		ElectricityBill e1=new ElectricityBill("shejal",5);
		ElectricityBill e2=new ElectricityBill("Aryan",10);
		ElectricityBill.setElectricityRateperUnit(14);
		e1.display();
		e2.display();
		double finalBillAmount=e1.calculateBillAmount();
		System.out.println("Electricity Bill in Rupees is: " + finalBillAmount);
	}
	
}
