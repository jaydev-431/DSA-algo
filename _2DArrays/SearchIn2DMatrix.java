package _2DArrays;

public class SearchIn2DMatrix {

    public static boolean binarySearch(int[] arr, int target) {
        int i = 0, j = arr.length - 1;

        while (i <= j) {
            int mid = i + (j - i) / 2;

            if (arr[mid] == target) {
                return true;
            } else if (arr[mid] > target) {
                j = mid - 1;
            } else {
                i = mid + 1;
            }
        }
        return false;
    }

    public boolean searchMatrix(int[][] matrix, int target) {
        for (int i = 0; i < matrix.length; i++) {
            if (binarySearch(matrix[i], target)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 3, 5, 7},
            {10, 11, 16, 20},
            {23, 30, 34, 60}
        };

        int target = 16;

        SearchIn2DMatrix obj = new SearchIn2DMatrix();

        boolean found = obj.searchMatrix(matrix, target);

        if (found) {
            System.out.println("Target found.");
        } else {
            System.out.println("Target not found.");
        }
    }
}