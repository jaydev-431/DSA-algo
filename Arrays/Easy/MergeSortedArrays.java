package Arrays.Easy;

import java.util.Arrays;

public class MergeSortedArrays {
	public static void MergeTwoSortedArrays(int[] arr1 , int[] arr2) {
		int m = arr1.length;
		int n = arr2.length;
		int left = m-1;
		int right = 0;
		while(left >=0 && right <n) {
			if(arr1[left]>arr2[right]) {
				int temp = arr2[right];
				arr2[right]=arr1[left];
				arr1[left]= temp;
				right++;
				left--;
			}else {
				break;
			}
		}
//		Arrays is a utility class in java  that provide many methods to work with arrays . 
		Arrays.sort(arr1);   // O( n logn ) .
		Arrays.sort(arr2);
		for(int i=0;i<m;i++) {
			System.out.print(arr1[i]+" ");
			
		}
		for(int i=0;i<n;i++) {
			System.out.print(arr2[i]+" ");
		}
		System.out.println();
	}
public static void main(String args[]) {
	int[] arr1 = {1,2,3,4};
	int[] arr2 = {5,6,7,8,9};
	MergeTwoSortedArrays(arr1, arr2);
	
}
}
