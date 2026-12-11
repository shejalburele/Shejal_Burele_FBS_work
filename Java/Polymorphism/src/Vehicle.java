
class Vehicle {
	String vehicleNumber;
	String model;
	String companyName;
	int noOfWheels;
	double price;
	
	Vehicle() {
		this.vehicleNumber = "NA";
		this.model = "NA";
		this.companyName = "NA";
		this.noOfWheels = 0;
		this.price = 0;
	}

	Vehicle(String vehicleNumber, String model, String companyName, int noOfWheels, double price) {
		super();
		this.vehicleNumber = vehicleNumber;
		this.model = model;
		this.companyName = companyName;
		this.noOfWheels = noOfWheels;
		this.price = price;
	}

	String getVehicleNumber() {
		return vehicleNumber;
	}

	void setVehicleNumber(String vehicleNumber) {
		this.vehicleNumber = vehicleNumber;
	}

	String getModel() {
		return model;
	}

	void setModel(String model) {
		this.model = model;
	}

	String getCompanyName() {
		return companyName;
	}

	void setCompanyName(String companyName) {
		this.companyName = companyName;
	}

	int getNoOfWheels() {
		return noOfWheels;
	}

	void setNoOfWheels(int noOfWheels) {
		this.noOfWheels = noOfWheels;
	}

	double getPrice() {
		return price;
	}

	void setPrice(double price) {
		this.price = price;
	}
	
	void brake() {
		System.out.println("Vehicle uses brakes to stop");
	}
	
	void display() {
		System.out.println("vehicle number is: " + this.vehicleNumber);
		System.out.println("model is: " + this.model);
		System.out.println("company name is: " + this.companyName);
		System.out.println("number of wheels is: " + this.noOfWheels);
		System.out.println("price is: " + this.price);
	}
}

class Bike extends Vehicle{
	int noOfStands;
	int noOfHelmets;
	String bikeCategory;
	
	Bike() {
		super();
		this.noOfStands = 0;
		this.noOfHelmets = 0;
		this.bikeCategory = "NA";
	}

	Bike(String vehicleNumber, String model, String companyName, int noOfWheels, double price, int noOfStands, int noOfHelmets, String bikeCategory) {
		super(vehicleNumber,model,companyName,noOfWheels,price);
		this.noOfStands = noOfStands;
		this.noOfHelmets = noOfHelmets;
		this.bikeCategory = bikeCategory;
	}

	int getNoOfStands() {
		return noOfStands;
	}

	void setNoOfStands(int noOfStands) {
		this.noOfStands = noOfStands;
	}

	int getNoOfHelmets() {
		return noOfHelmets;
	}

	void setNoOfHelmets(int noOfHelmets) {
		this.noOfHelmets = noOfHelmets;
	}

	String getBikeCategory() {
		return bikeCategory;
	}

	void setBikeCategory(String bikeCategory) {
		this.bikeCategory = bikeCategory;
	}
	
	void brake() {
		System.out.println("Bike uses disc or drum brakes to stop");
	}
	
	void display() {
		super.display();
		System.out.println("number of stands: " + this.noOfStands);
		System.out.println("number of helmets: " + this.noOfHelmets);
		System.out.println("bike category is: " + this.bikeCategory);
	}
}

class Car extends Vehicle{
	String hasPowerSteering;
	String driveMode;
	int parkingAssistSensors;
	
	Car() {
		super();
		this.hasPowerSteering = "NA";
		this.driveMode = "NA";
		this.parkingAssistSensors = 0;
	}

	Car(String vehicleNumber, String model, String companyName, int noOfWheels, double price, String hasPowerSteering, String driveMode, int parkingAssistSensors) {
		super(vehicleNumber,model,companyName,noOfWheels,price);
		this.hasPowerSteering = hasPowerSteering;
		this.driveMode = driveMode;
		this.parkingAssistSensors = parkingAssistSensors;
	}

	String getHasPowerSteering() {
		return hasPowerSteering;
	}

	void setHasPowerSteering(String hasPowerSteering) {
		this.hasPowerSteering = hasPowerSteering;
	}

	String getDriveMode() {
		return driveMode;
	}

	void setDriveMode(String driveMode) {
		this.driveMode = driveMode;
	}

	int getParkingAssistSensors() {
		return parkingAssistSensors;
	}

	void setParkingAssistSensors(int parkingAssistSensors) {
		this.parkingAssistSensors = parkingAssistSensors;
	}
	
	void brake() {
		System.out.println("Car uses hydraulic brakes to stop");
	}
	
	void display() {
		super.display();
		System.out.println("has power steering: " + this.hasPowerSteering);
		System.out.println("drive mode is: " + this.driveMode);
		System.out.println("parking assist sensors is: " + this.parkingAssistSensors);
	}
}

class Bus extends Vehicle{
	int passengerCapacity;
	int standingCapacity;
	
	Bus() {
		super();
		this.passengerCapacity = 0;
		this.standingCapacity = 0;
	}

	Bus(String vehicleNumber, String model, String companyName, int noOfWheels, double price, int passengerCapacity, int standingCapacity) {
		super(vehicleNumber,model,companyName,noOfWheels,price);
		this.passengerCapacity = passengerCapacity;
		this.standingCapacity = standingCapacity;
	}
	
	void brake() {
		System.out.println("bus uses air brakes to stop");
	}
	
	void display() {
		super.display();
		System.out.println("passenger capacity is: " + this.passengerCapacity);
		System.out.println("standing capacity is: " + this.standingCapacity);
	}
	
}

class Test6{
	public static void main(String[] args) {
		Vehicle v1=new Vehicle("MH32-2345","dream yuga","honda",2,100000);
		v1.display();
		v1.brake();
		v1=new Bike("MH34-3456","splender plus","hero",2,150000,1,1,"sport");
		v1.display();
		v1.brake();
		v1=new Car("MH31-9999","swift","maruti suzuki",4,900000,"yes","manual",2);
		v1.display();
		v1.brake();
		v1=new Bus("MH36-9876","volvo-900","volvo",4,1500000,60,10);
		v1.display();
		v1.brake();
	}
}
