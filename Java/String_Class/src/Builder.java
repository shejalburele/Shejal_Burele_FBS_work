
class Builder {
	public static void main(String[] args) {
		String s1="Hello";
		
		StringBuilder sb= new StringBuilder(s1);
		
//		sb.append(" Java");
//		sb.insert(2, "Shejal");
//		sb.replace(1, 4,"ABC");
//		sb.delete(1, 3);
//		sb.deleteCharAt(2);
//		sb.reverse();
//		sb.charAt(5);
//		sb.setCharAt(2,'s');
//		s1=sb.toString(); 
		
		System.out.println(sb);
		System.out.println(sb.length());
		System.out.println(sb.capacity());
	}

}
