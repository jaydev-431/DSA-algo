package BackTracking;

import java.util.ArrayList;
import java.util.List;



public class Subsets {
	public static void Numbers(List<List<Integer>> result , List<Integer> current,int[] arr, int i) {
		if(i== arr.length) {
			result.add( new ArrayList (current));
			return ;
		}
		current.add(arr[i]);
		Numbers(result , current , arr , i+1);
		current.remove(current.size()-1);
		Numbers(result , current , arr , i+1);

	}
	public static void BackTrack(String s ,String  ans, int i) {
		if(i== s.length() ) {
			System.out.println(ans);
			return ;
		}
		BackTrack( s , ans+s.charAt(i) , i+1);
		BackTrack(s , ans , i+1);
	}

	public static void main(String a[]) {
		int[] arr = {1,2,3,4};
		String s = "abc";
		BackTrack(s,"",0);
		List<List<Integer>> result = new ArrayList<List<Integer>>();
		Numbers(result,new ArrayList<Integer>(), arr , 0 );
		System.out.println(result.size());
		
	}
}
