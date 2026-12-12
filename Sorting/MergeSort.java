package Sorting;

public class MergeSort {

	public void merge(int[] arr , int low , int mid , int high) {
		int[] temp = new int[high - low +1];
		int p1 = low , p2 = mid+1 ;
		int k= 0;
		while(p1<=mid && p2 <=high) {
			if(arr[p1] < arr[p2] ) {
				temp[k] = arr[p1];
				p1++;
			}else {
				temp[k] = arr[p2] ;
				p2++;
			}
			k++ ;
		}
		while(p1<=mid) {
			temp[k++] = arr[p1++];
		}
		while(p2<=high) {
			temp[k++] = arr[p2++];
		}
		for(int i=0 ; i<high-low+1 ; i ++) {
			arr[i+low] = temp[i];
		}
	}
	public void mergeSort(int[] arr , int low , int high) {
		if(low < high) {
			int mid = (low+high)/2;
		 	mergeSort(arr,low,mid);
		 	mergeSort(arr,mid+1, high);
		 	merge(arr,low,mid,high);
			
		}
	}
	public void print(int[] arr) {
		for(int i=0 ;i<arr.length;i++) {
			System.out.print(arr[i]+" ");
	}
			System.out.println();
	}
	public static void main(String args[]) {
		int arr[] = {9,8,7,6,5,4,2} ;
		MergeSort mg = new MergeSort();
				mg.mergeSort(arr,0,arr.length-1);
				mg.print(arr);
		}
}
