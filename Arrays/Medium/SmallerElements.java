package Arrays.Medium;

public class SmallerElements {
	
	public static void mergeSort(int[] arr , int i , int mid , int j ) {
		int temp[] = new int[j-i-1];
		int p1 = i , p2 = mid ;
		while(p1<mid && p2 < j) {
//			if()
		}
	}
	
	public static void merge(int[] arr , int i,int j ) {
		if(i<j) {
			int mid = (i+j)/2 ;
			merge(arr,i,mid);
			merge(arr,mid+1,j);
			mergeSort(arr,i,mid,j);
		}
	}
	public static void main(String args[]) {
		int arr[] = { 5,2,6,1};
	}
}
