package BackTracking;

public class Array {

	public static void Fill(int[] arr,int i,int val) {
		if(i==arr.length) {
			PrintArr(arr);
			return ;
		}
		arr[i]=val;
		Fill(arr, i+1, val+1);
		arr[i] = val-2;  // Bactracking step .
	}
	public static void PrintArr(int arr[]) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+ " ");
		}
		
		System.out.println();
	}
	public static void main(String args[]) {
		int[] arr = new int[5];
		int start =0 ;
		Fill(arr, start, 1);
		PrintArr(arr);
	}
}
