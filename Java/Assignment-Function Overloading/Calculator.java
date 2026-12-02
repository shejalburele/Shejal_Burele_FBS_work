class Calculator{
	//Add method
	void add(int a,int b){
		System.out.println(a+b);
		System.out.println("void add(int a,int b)");
	}

	void add(int a,double b){
		System.out.println(a+b);
		System.out.println("void add(int a,double b)");	
	}

	void add(double a,int b){
		System.out.println(a+b);
		System.out.println("void add(double a,int b)");
	}

	void add(double a,double b){
		System.out.println(a+b);
		System.out.println("void add(double a,double b)");
	}


	//sub method
	void sub(int a,int b){
		System.out.println(a-b);
		System.out.println("void sub(int a,int b)");
	}

	void sub(int a,double b){
		System.out.println(a-b);
		System.out.println("void sub(int a,double b)");	
	}

	void sub(double a,int b){
		System.out.println(a-b);
		System.out.println("void sub(double a,int b)");
	}

	void sub(double a,double b){
		System.out.println(a-b);
		System.out.println("void sub(double a,double b)");
	}

	
	//mul method
	void mul(int a,int b){
		System.out.println(a*b);
		System.out.println("void mul(int a,int b)");
	}

	void mul(int a,double b){
		System.out.println(a*b);
		System.out.println("void mul(int a,double b)");	
	}

	void mul(double a,int b){
		System.out.println(a*b);
		System.out.println("void mul(double a,int b)");
	}

	void mul(double a,double b){
		System.out.println(a*b);
		System.out.println("void mul(double a,double b)");
	}


	
	//div method
	void div(int a,int b){
		System.out.println(a/b);
		System.out.println("void div(int a,int b)");
	}

	void div(int a,double b){
		System.out.println(a/b);
		System.out.println("void div(int a,double b)");	
	}

	void div(double a,int b){
		System.out.println(a/b);
		System.out.println("void div(double a,int b)");
	}

	void div(double a,double b){
		System.out.println(a/b);
		System.out.println("void div(double a,double b)");
	}
}
class Overloading{
	public static void main(String[] args){
		Calculator c1;
		c1=new Calculator();
		//add call
		c1.add(2,2);
		c1.add(12,2.5);
		c1.add(12.5,2);
		c1.add(12.5,2.5);

		//sub call
		c1.sub(2,2);
		c1.sub(12,2.5);
		c1.sub(12.5,2);
		c1.sub(12.5,2.5);

		//mul call
		c1.mul(2,2);
		c1.mul(12,2.5);
		c1.mul(12.5,2);
		c1.mul(12.5,2.5);

		//div call
		c1.div(2,2);
		c1.div(12,2.5);
		c1.div(12.5,2);
		c1.div(12.5,2.5);
}
}
