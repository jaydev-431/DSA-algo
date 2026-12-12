package _2DArrays;

public class SetMatrixZeros {

	
//	My own approach O(n^2)
	    public static void setZeroes(int[][] matrix,int i ,int j){
	        int ti=i,tj=j;
	        while(ti >=0 ){
	            matrix[ti][tj]=0;
	            ti--;
	        }
	        ti=i;
	        tj=j;
	        while(tj>=0){
	            matrix[ti][tj]=0;
	            tj--;
	        }
	        tj=j;
	        ti=i;
	        while(tj<matrix[0].length){
	            matrix[ti][tj]=0;
	            tj++;
	        }
	        tj=j;
	        ti=i;
	        while(ti<matrix.length){
	            matrix[ti][tj]=0;
	            ti++;
	        }
	        tj=j;
	        ti=i;
	    }
	    public static void setZeroes(int[][] matrix) {
	        int[][] arr = new int[matrix.length][matrix[0].length];
	        for(int i=0;i<matrix.length;i++){
	            arr[i]=matrix[i].clone();
	        }
	        for(int i=0;i<matrix.length;i++){
	            for(int j=0;j<matrix[0].length;j++){
	                if(matrix[i][j]==0){
	                    setZeroes(arr,i,j);
	                }
	            }
	        }
	        for(int i=0;i<matrix.length;i++){
	            matrix[i] = arr[i].clone();
	        }
	    
	}
//	    public static void main(String args[]) {
//	    	int[][] matrix=;
//	    	setZeroes(null);
//	    }
}
