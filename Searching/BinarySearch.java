package Searching;

public class BinarySearch {

	public static boolean binarySearch(int[] arr,int target){
        int i=0,j=arr.length-1;
        while(i<=j){
        int mid = (i+(j-i))/2;
        if(arr[mid]==target){
            return true;
        }
        else if(arr[mid] > target){
            j=mid-1;
        }else if(arr[mid] < target){
                i=mid+1;
        }
    }
    return false;
    }
	public static void main(String args[]) {
		int[] arr= {1,2,3,4,5,6,7,8};
		if(binarySearch(arr, 4)) {
			System.out.println("found");
		}else {
			System.out.println("not found");
		}
	}
}
