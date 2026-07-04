package Binary_search.Binary_Search_2D;

import java.util.Arrays;

public class BinarySearch2D {
    public static void main(String[] args) {
        int[][] matrix = {
            {10, 20, 30, 40},
            {15, 25, 35, 45},
            {28, 29, 37, 49},
            {33, 34, 38, 50}
        };

        System.out.println(Arrays.toString(SearchTarget(matrix, 0)));
    }

    static int[] SearchTarget(int[][] matrix, int target){
        int row = 0;
        int colum = matrix.length - 1;

        while(row < matrix.length && colum >0){

            if(matrix[row][colum] == target){
                return new int[]{row, colum};
            }else if(matrix[row][colum] > target){
                colum--;
            }else{
                row++;
            }
        }
        return new int[] {-1, -1};
    }
}
