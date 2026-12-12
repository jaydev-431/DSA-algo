package Searching;

public class RotatedSortedArray {
	
	public static int search(int[] arr , int si , int ei , int target) {
		int mid = (si+ei)/2; 
		if(arr[mid]==target) {
			return mid ;
		}
		if(arr[si]<=mid) {
//		on L1 
		if(target >= arr[si] && target<= arr[mid]) {
//			left
			return search(arr,si,mid,target);
		}else {
//			right 
			return search(arr,mid,ei,target);
		}
		}else {
//		on L2 
		if(target <= arr[ei] && target >= arr[mid]) {
			return search(arr,mid+1,ei,target);
		}else {
			return search(arr,si,mid-1,target);
		}
		}
		
	}
	
	public static void main(String args[]) {
		int [] arr = {7,8,9,1,2,3,4} ;
		int t = 3 ;
		int t1 = 8 ;
	}

}
