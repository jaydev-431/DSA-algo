package Searching;

import java.util.Random;

public class RandomNumber {

		
	
	public static int random(int[] nums) {
		Random r = new Random();
//		for(int i=0 ;i<nums.length ;i++) {
//			
//		}
		int j= r.nextInt(nums.length);
		return nums[j];
	}
	
	public static void main(String[] args) {
		int[] nums = {9,34,23,6,7,45,34};
		System.out.println(random(nums));
	}
}
