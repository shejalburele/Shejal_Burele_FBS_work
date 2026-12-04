
class Merge {
	public static void main(String[] args){
		int[] arr=new int[] {1,2,3,4,5};
		int[] brr=new int[] {6,7,8,9,10};
		int[] crr=new int[10];
		for(int i=0;i<arr.length;i++) {
			crr[i]=arr[i];
		}
		for(int i=0;i<brr.length;i++) {
			crr[i+5]=brr[i];
		}
		for(int i=0;i<crr.length;i++) {
			System.out.println(crr[i]);
		}
	}

}
