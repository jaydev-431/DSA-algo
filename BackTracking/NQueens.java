package BackTracking;

public class NQueens {
	public static void Print(char[][] arr) {
		for(int i=0;i<arr.length;i++) {
			for(int j=0;j<arr[0].length;j++) {
				System.out.print(arr[i][j]+ " ");
			}
			System.out.println("");
	}
	}
	public static void Arrange(char[][] arr,int row) {
		if(row == arr.length) {
			Print(arr);
			return ;
		}
		for(int i=0;i<arr.length;i++) {
//			arr[i][j]=
		}
	}
	public static void main(String a[]) {
		int n = 5;
		char[][] arr = new char[n][n];
		for(int i=0 ;i<n;i++) {
			for(int j=0;j<n;j++) {
				arr[i][j] = '*' ;
			}
		
		}
//		Arrange(arr,0,0);
	}
}
