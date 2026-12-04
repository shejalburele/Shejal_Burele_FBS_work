
class MinMax {
	public static void main(String[] args) {
		int[] arr=new int[] {40,20,60,80,90};
		int max=arr[0];
		int min=arr[0];
		for(int i=1;i<arr.length;i++) {
			if(arr[i]>max) {
				max=arr[i];
			}
		}
		System.out.println("maximum number is: " + max);
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]<min) {
				min=arr[i];
			}
		}
		System.out.println("minimum number is: " + min);
	}

}
