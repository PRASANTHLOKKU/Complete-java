package Arrays;

public class Practice_2D {
    public static void main(String[] args) {
        int[][] arr = {
            {3,5,9},
            {7,6,2},
            {4,3,5}
        };

        int[][] arr2 = {
            {1,5,2},
            {6,8,4},
            {3,9,7}
        };

        int[][] arr3 = new int[3][3];

        add(arr, arr2, arr3);

    }

    // Basic add operation
    static void add(int[][] arr,int[][] arr2,int[][] arr3){
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                arr3[i][j] = arr[i][j] + arr2[i][j];
            }
        }

        for(int k = 0; k < arr3.length; k++){
            for(int l = 0; l < arr3[k].length; l++){
                System.out.print(arr3[k][l] + " ");
            }
            System.out.println();
        }
    }
    

}
