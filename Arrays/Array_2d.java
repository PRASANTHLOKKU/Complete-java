package Arrays;

public class Array_2d {
    public static void main(String[] args){

        // Creating 2D arrays
        // int[][] arr = new int[3][5];
        // int[][] rr2 = {
        //     {1,2,3},
        //     {4,5,6},
        //     {7,8,9}
        // };
        // int[][] arr3;
        // arr3 = new int[5][8];

        // Creating jagger array

        int[][] arr4 = new int[3][];

        arr4[0] = new int[2];
        arr4[1] = new int[5];
        arr4[2] = new int[9];


        for(int  i = 0; i < arr4.length; i++){
            for(int j = 0; j < arr4[i].length; j++){
                System.out.print(arr4[i][j] + " ");
            }
            System.out.println();
        }


        /*int[][] arr = {
            {1,2,3},
            {4,5,6},
            {7,8,9}
        };

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j]);
                if(i < arr[j].length){
                    System.out.print(", ");
                }
            }
            System.out.println();
        }*/
    }
}
