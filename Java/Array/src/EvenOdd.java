
class EvenOdd {
	public static void main(String[] args) {
		int[] arr=new int[] {1,2,3,4,5,6};
		int[] even=new int[3];
		int[] odd=new int[3];
		int e=0;
		int o=0;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]%2==0) {
				even[e]=arr[i];
				e++;
			}
			else {
				odd[o]=arr[i];
				o++;
			}
		}
		System.out.println("even numbers are:");
		for(int i=0;i<even.length;i++) {
			System.out.println(even[i]);
		}
		
		System.out.println("odd numbers are:");
		for(int i=0;i<odd.length;i++) {
			System.out.println(odd[i]);
		}
		
		
		
	}

}
