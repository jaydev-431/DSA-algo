package Stack;

import java.util.ArrayList;
import java.util.Collections;

public class MaxAreaInHistogram {

	 public static int largestRectangleArea(int[] heights) {
	        // int[] arr = new int[];
	        ArrayList<Integer> list = new ArrayList<>();
	        int max = 0;
	        for(int i=0;i<heights.length;i++){
	            for(int j=i;j<heights.length;j++){
	                list.add(heights[j]);
	                int min = Collections.min(list);
	                int area = min*(list.size());
	                max = Math.max(max,area);
	            }
	            list.clear();
	        }
	        return max ; 
	    }
	
	 public static int largestRectangleAreaOPT(int[] heights) {
		 
		 return 1;
	 }
	
	public static void main(String args[]) {
		int[] heights = {2,1,5,6,2,3};
		System.out.println(largestRectangleArea(heights));
	}
}
