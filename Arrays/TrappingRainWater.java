package Arrays;

public class TrappingRainWater {
	
	public static void TrappingRainWater(int[] arr) {
		
	int[] prefix = new int[arr.length];
	int[] suffix = new int[arr.length];
	prefix[0] = arr[0];
	suffix[arr.length-1] = arr[arr.length-1];
	for(int i=1;i<arr.length;i++) {
		prefix[i] = Math.max(arr[i], prefix[i-1]);
	}
	for(int i=arr.length-2;i>=0;i--) {
		suffix[i] = Math.max(arr[i], suffix[i+1]);
	}
	int water =0;
	for(int i=0;i<arr.length;i++) {
	int leftMax = prefix[i];
	int rightMax = suffix[i];
	water += Math.max(leftMax, rightMax) - arr[i];
	}
	System.out.println("Trapped water :" + water);
	
	}
	
	
	
	
	public static void main(String args[]) {
		int[] arr = {1,9,4,5,6,2,56,5};
		TrappingRainWater(arr);
		
	}
}
