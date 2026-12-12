package _2DArrays;

public class Matrix {

//	public static int DiagnolSumBruteForce(int[][] arr) {
//		
//		
//		return ;
//	}
	
	public static void rotate(int[][] arr) {
		
	}
	
	public static int DiagnolSumOptimal(int[][] arr) {
		int sum =0 ;
		for(int i=0;i<arr.length;i++) {
			sum += arr[i][i];
			if(i != arr.length-1-i) {
				sum += arr[i][arr.length-1-i];
			}
		}
		return sum ;
	}
	public static void main(String args[]) {
		int[][] arr = {{1,2,3},{4,5,6},{7,8,9}};
		int sum = DiagnolSumOptimal(arr);
		System.out.println(sum);
	}
}
