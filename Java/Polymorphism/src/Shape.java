
class Shape {
	double area;

	Shape(double area) {
		this.area = area;
	}

	double getArea() {
		return area;
	}

	void setArea(double area) {
		this.area = area;
	}
	
	double calculateArea() {
		return area;
	}
	
	void display() {
		System.out.println("area is: " + this.area);
	}
}

class Circle extends Shape{ 
	double radius;

	Circle(double area, double radius) {
		super(area);
		this.radius = radius;
	}

	double getRadius() {
		return radius;
	}

	void setRadius(double radius) {
		this.radius = radius;
	}
	
	double calculateArea() {
		return area=3.14 * radius * radius ;
	}
	
	void display() {
		super.display();
		System.out.println("radius is: " + this.radius);
	}
}

class Triangle extends Shape{
	double base;
	double heigth;
	
	Triangle(double area, double base, double heigth) {
		super(area);
		this.base = base;
		this.heigth = heigth;
	}

	double getBase() {
		return base;
	}

	void setBase(double base) {
		this.base = base;
	}

	double getHeigth() {
		return heigth;
	}

	void setHeigth(double heigth) {
		this.heigth = heigth;
	}
	
	double calculateArea() {
		return area=0.5 * base * heigth;
	}
	
	void display() {
		super.display();
		System.out.println("base is: " + this.base);
		System.out.println("heigth is: " + this.heigth);
	}
}

class Rectangle extends Shape{
	double length;
	double breadth;
	
	Rectangle(double area, double length, double breadth) {
		super(area);
		this.length = length;
		this.breadth = breadth;
	}

	double getLength() {
		return length;
	}

	void setLength(double length) {
		this.length = length;
	}

	double getBreadth() {
		return breadth;
	}

	void setBreadth(double breadth) {
		this.breadth = breadth;
	}
	
	double calculateArea() {
		return area=length * breadth;
	}
	
	void display() {
		super.display();
		System.out.println("length is: " + this.length);
		System.out.println("breadth is: " + this.breadth);
	}
	
}

class Test4{
	public static void main(String[] args) {
		Shape s1=new Shape(15);
		s1.display();
		System.out.println(s1.calculateArea());
		s1=new Circle(15.5,5);
		s1.display();
		System.out.println(s1.calculateArea());
		s1=new Triangle(10,10,2);
		s1.display();
		System.out.println(s1.calculateArea());
		s1=new Rectangle(100,10,10);
		s1.display();
		System.out.println(s1.calculateArea());
		
	}
}
