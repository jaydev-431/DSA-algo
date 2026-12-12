package Sorting;

public class SelectionSort {
	
	public static void SelectionSort(int[] ar) {
		for(int i=0;i<ar.length-1;i++) {
			int minPos =i;
			for(int j=i+1 ; j<ar.length;j++) {
				if(ar[minPos] > ar[j]) {
					minPos = j ;
				}
			}
			int temp = ar[minPos];
			ar[minPos] = ar[i];
			ar[i] = temp;
		}
		for(int i=0;i<ar.length;i++) {
			System.out.print(ar[i]+" ");
		}
	}

	public static void main(String args[]) {
		int[] arr = { 53,142,1,4,5,2,3 };
		SelectionSort(arr);
		
	}
}
