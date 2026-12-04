
class AddTwoArray {
	public static void main(String[] args) {
		int[] arr=new int[]{10,20,30,40,50};
		int[] brr=new int[]{90,80,70,60,50};
		int[] crr=new int[5];
		for(int i=0;i<5;i++) {
			crr[i]=arr[i]+brr[i];
			System.out.println(crr[i]);
		}
	
	}

}
