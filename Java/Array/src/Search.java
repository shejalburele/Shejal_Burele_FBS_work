
class Search {
	public static void main(String[] args) {
		int[] arr=new int[] {30,15,17,50,44};
		int num=15;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==num) {
				System.out.println("element found at index: " + i);
			}
		}
	}

}
