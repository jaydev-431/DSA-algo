package Arrays;

public class ContainerWithMostWater {
	
	public static int TwoPointers(int[] arr) {
		 int max =0;
	        int i=0,j=arr.length-1;
	        while(i<j){
	            max= Math.max(Math.min(arr[i],arr[j])*(j-i),max);
	            if(arr[i]<arr[j]){
	                i++;
	            }else{
	                j--;
	            }
	        }
	        return max;
	    }
	
	public static int maxArea(int[] height) {
        int water =0 ;
        int max =0;
        for(int i=0;i<height.length-1;i++){
            for(int j=i+1;j<height.length;j++){
                int dist = j-i;
                int h  = Math.min(height[i],height[j]);
                water = dist*h;
                max = Math.max(water,max);
            }
        }
        return max;
    }
public static void main(String args[]) {
	int[] arr = {1,8,6,2,5,4,8,3,7};
	int water = maxArea(arr);
	System.out.println("container with most water Using brute force O(n^2):"+water);
	int w = TwoPointers(arr);
	System.out.println("Using twoPointers in O(n):"+w);
}
}
