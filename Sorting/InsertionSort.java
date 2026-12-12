package Sorting;

public class InsertionSort {

	public static void insertionSort(int[] arr) {
		for(int i=1;i<arr.length ; i++) {
			int j=i;
			while(j>0 && arr[j-1] > arr[j] ) {
				int temp = arr[j-1];
				arr[j-1] = arr[j];
				arr[j]= temp ;
				j--; 
			}
		}
		for(int i=0 ;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}
		
	public static void main(String args[]) {
		int[] arr = { 53,142,1,4,5,2,3 };
		insertionSort(arr);
		
	}
}
