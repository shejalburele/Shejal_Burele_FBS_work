
class LibraryUser {
	String userName;
	int numberOfDays;
	static double fineCharge=10;
	LibraryUser(String userName, int numberOfDays) {
		this.userName = userName;
		this.numberOfDays = numberOfDays;
	}
	String getUserName() {
		return userName;
	}
	void setUserName(String userName) {
		this.userName = userName;
	}
	int getNumberOfDays() {
		return numberOfDays;
	}
	void setNumberOfDays(int numberOfDays) {
		this.numberOfDays = numberOfDays;
	}
	static double getFineCharge() {
		return fineCharge;
	}
	static void setFineCharge(double charge) {
		fineCharge = charge;
	}
	
	void display() {
		System.out.println("user name is: " + this.userName);
		System.out.println("number of days book is return late is: " + this.numberOfDays);
		System.out.println("fine per day is: " + fineCharge);
	}
	
	void calculateFine() {
		double totalFine=getNumberOfDays() * getFineCharge();
		System.out.println("Total fine is: " + totalFine);
	}
	
}

class Test3{
	public static void main(String[] args) {
		LibraryUser l1=new LibraryUser("shejal",2);
		LibraryUser l2=new LibraryUser("shreyas",5);
		l2.calculateFine();
	}
}
