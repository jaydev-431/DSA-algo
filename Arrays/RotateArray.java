package Arrays;

import java.util.*;
//import java.util.Collections;


public class RotateArray {
	
	 public static void reverse(int[] arr , int start , int end){
	        int i = start , j = end ;
	        while(i<j){
	            int temp = arr[i];
	            arr[i] = arr[j] ;
	            arr[j] = temp ;
	            i++;j--;
	        }
	    }
	    public void rotate(int[] nums, int k) {
	        if (k> nums.length){
	            k = k%nums.length ;
	        }
	        int i = 0 , j = nums.length-1 ;
	        reverse(nums,i,j);
	        j = k-1 ;
	        reverse(nums, i,j);
	        reverse(nums,k , nums.length-1);
	    }
	public static void Rotate(int[] arr,int k) {
		int i=0,j=k-1;
		while(i<j) {
			int temp = arr[i];
			arr[i] = arr[j];
			arr[j] = temp;
			i++;j--;
		}
		
		
		
	}
public static void main(String args[]) {
	int[] arr = {1,2,3,4,5,6,7};
	int k=3;
	Arrays.sort(arr);
    for(int m =0,n=arr.length-1;m<n;m++,n--) {
    	int t = arr[m];
    	arr[m ]= arr[n];
    	arr[n ]= t;
    }
//    first partition .
	Rotate(arr, k);
//	Second partition 
//	Rotate
	for(int z=0;z<arr.length;z++) {
		System.out.print(arr[z]+" ");
	}
}
}
