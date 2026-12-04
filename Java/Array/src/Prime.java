
class Prime {
	public static void main(String[] args) {
		int[] arr=new int[] {8,5,9,2,4,6,3};
		System.out.println("prime numbers are: ");
		for(int i=0;i<arr.length;i++) {
			int flag=0;
			for(int j=2;j<arr[i];j++){
				if(arr[i]%j==0) {
					flag=1;
					break;
				}	
			}
			if(flag==0) {
				System.out.println(arr[i]);
			}
		}
	}

}
