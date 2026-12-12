package Sorting;

public class BubbleSort {
	public static void PrintArr(int[] arr) {
		for(int i=0;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
			
	}
		System.out.println();
	}
	
	public static void Sort(int arr[]) {
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-i;j++) {
				if(arr[j]>arr[j+1]) {
					int temp = arr[j];
					arr[j] = arr[j+1];
					arr[j+1] = temp;
				}
			}
			PrintArr(arr);
		}
//		for(int i=0;i<arr.length;i++) {
//			System.out.print(arr[i]+" ");
//		}
	}

	public static void main(String args[]) {
		int[] arr = { 53,142,1,4,5,2,3 };
		Sort(arr);
	}
}
