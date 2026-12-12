package Greedy;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;

public class ActivitySelection {

	public static void main(String args[]) {
//		Given N activities of start time and end times , select the maximum no.of activities can be done by deadline .
//		Start time and end time are sorted accordingly .
		int[] start = {1,3,0,5,8,5};
		int[] end = {2,4,6,7,9,9};
		
		int[][] activities = new int[start.length][3];
		for(int i=0;i<start.length;i++) {
			activities[i][0] = i;
			activities[i][1] = start[i];
			activities[i][2] = end[i]; 
		}
//		short form any function - lamba function
//		In java comparators is an interface to compare objects in java .
		Arrays.sort(activities,Comparator.comparingDouble(o->o[2]));
		
		
		ArrayList<Integer> list = new ArrayList<Integer>();
		int jobs = 1;
		list.add(0);
		int last = end[0];
		for(int i=1;i<start.length;i++) {
			if(start[i]>=last) {
				jobs++;
				list.add(i);
				last = end[i];
			}
		}
		System.out.println("MAx no.of jobs :"+jobs);
		for(int num:list) {
			System.out.print(num+" " );
		}
	}
}
