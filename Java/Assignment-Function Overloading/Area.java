class Shape{
	double area;
	void calculateArea(Triangle t){
	area=0.5* t.getBase() * t.getHeigth();
	System.out.println("the Area of Triangle is: "+area);
	}

	void calculateArea(Rectangle r){
	area=r.getLength() * r.getBreadth();
	System.out.println("the Area of Rectangle is: "+area);
	}

	void calculateArea(Circle c){
	area=3.14 * c.getRadius() * c.getRadius();
	System.out.println("the Area of Circle is: "+area);
	}
}

class Triangle{
	double base;
	double heigth;

	Triangle(){
		this.base=12;
		this.heigth=6;
	}

	Triangle(double b,double h){
		this.base=b;
		this.heigth=h;
	}

	void setBase(double b){
		this.base=b;
	}

	void setHeigth(double h){
		this.heigth=h;
	}

	double getBase(){
		return this.base;
	}

	double getHeigth(){
		return this.heigth;
	}

	void display(){
		System.out.println("Base is: "+this.base);
		System.out.println("Heigth is: "+this.heigth);
	}
}

class Rectangle{
	double length;
	double breadth;

	Rectangle(){
		this.length=12;
		this.breadth=6;
	}

	Rectangle(double l,double b){
		this.length=l;
		this.breadth=b;
	}

	void setLength(double l){
		this.length=l;
	}

	void setBreadth(double b){
		this.breadth=b;
	}

	double getLength(){
		return this.length;
	}

	double getBreadth(){
		return this.breadth;
	}

	void display(){
		System.out.println("length is: "+this.length);
		System.out.println("breadth is: "+this.breadth);
	}
}

class Circle{
	double radius;

	Circle(){
		this.radius=12;
	}

	Circle(double r){
		this.radius=r;
	}

	void setRadius(double r){
		this.radius=r;
	}

	double getRadius(){
		return this.radius;
	}

	void display(){
		System.out.println("radius is: "+this.radius);
	}
}
	
class Overloading{
	public static void main(String[] args){
	Shape s=new Shape();
	Triangle t=new Triangle(10,6);
	s.calculateArea(t);
	Rectangle r=new Rectangle(10,20);
	s.calculateArea(r);
	Circle c=new Circle(5);
	s.calculateArea(c);
}
}
