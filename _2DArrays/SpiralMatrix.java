package _2DArrays;

import java.util.ArrayList;
import java.util.List;

public class SpiralMatrix {

	 public List<Integer> spiralOrder(int[][] matrix) {
	        int startRow = 0;
	        int startCol =0;
	        int endRow = matrix.length-1 ;
	        int endCol = matrix[0].length-1 ;
	        ArrayList<Integer> list = new ArrayList<>();
	        while(startRow <= endRow && startCol <= endCol){
	            // 1st loop
	            for(int i = startCol ;i<=endCol;i++){
	                list.add(matrix[startRow][i]);
	            }
	            // 2nd loop
	            for(int i=startRow+1 ;i<=endRow;i++){
	                list.add(matrix[i][endCol]);
	            }
	            // 3rd loop
	            if(startRow<endRow){
	            for(int i =endCol-1 ; i>=startCol ;i-- ){
	                list.add(matrix[endRow][i]);
	            }
	            }
	            // 4rth loop
	            if(startCol<endCol){
	            for(int i=endRow-1 ; i>startRow;i--){
	                list.add(matrix[i][startCol]);
	            }
	            }
	            startRow++;
	            startCol++;
	            endRow--;
	            endCol--;
	        }
	        return list;
	    }
	public static void main(String args[]) {
		
	}
}
