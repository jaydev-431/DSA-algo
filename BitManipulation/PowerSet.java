package BitManipulation;

import java.util.ArrayList;
import java.util.List;

public class PowerSet {
	
	public static void generateSubSequences(int[] arr) {
		int n  = arr.length;
		int subsets = 1<<n ;
		System.out.println("subsets:"+subsets);
		List<List<Integer>> ml = new ArrayList<>();
		for(int i=0 ;i<subsets;i++) {
			List<Integer> temp = new ArrayList<>();
			for(int j=0 ;j<n;j++) {
				if((i&(1<<j))!=0) {
					temp.add(arr[j]);
				}
			}
			ml.add(temp);
		}
		System.out.println(ml);
		
	}
		public static void main(String[] args) {
		int[] arr = {1,2,3,4,5,6};	
		generateSubSequences(arr);
		}
}
