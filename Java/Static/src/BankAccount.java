
class BankAccount {
	int accountNumber;
	String holderName;
	double currentBalance;
	static double interestRate=7;
	BankAccount(int accountNumber, String holderName, double currentBalance) {
		super();
		this.accountNumber = accountNumber;
		this.holderName = holderName;
		this.currentBalance = currentBalance;
	}
	int getAccountNumber() {
		return accountNumber;
	}
	void setAccountNumber(int accountNumber) {
		this.accountNumber = accountNumber;
	}
	String getHolderName() {
		return holderName;
	}
	void setHolderName(String holderName) {
		this.holderName = holderName;
	}
	double getCurrentBalance() {
		return currentBalance;
	}
	void setCurrentBalance(double currentBalance) {
		this.currentBalance = currentBalance;
	}
	static double getInterestRate() {
		return interestRate;
	}
	static void setInterestRate(double ir) {
		interestRate = ir;
	}
	
	void display() {
		System.out.println("Account Number is: " + this.accountNumber);
		System.out.println("Holder Name is: " + this.holderName);
		System.out.println("Current Balance is: " + this.currentBalance);
		System.out.println("Interest Rate is: " + interestRate);
	}
	
}

class Test{
	public static void main(String[] args) {
		BankAccount b1=new BankAccount(101,"shejal",100000);
		b1.display();
		BankAccount b2=new BankAccount(102,"shreyas",200000);
		b2.display();
		BankAccount b3=new BankAccount(10,"Aryan",150000);
		b3.display();
		BankAccount.setInterestRate(9);
		b1.display();
		b2.display();
		b3.display();
	}
}
