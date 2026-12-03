
class Demo2 {
	public static void main(String[] args) {
		String s1="Hello";
		String s2="Hello";
		String s3=new String("Hello");
		
		System.out.println(s1.compareTo(s3));
		System.out.println(s1.contentEquals(s3));
		

		if(s1==s2) {
			System.out.println("Same...!!!");
			
		}
		else {
			System.out.println("Different...!!!");
		}
		
		if(s1==s3) {
			System.out.println("Same");
		}
		else {
			System.out.println("Different");
		}
	}

}
