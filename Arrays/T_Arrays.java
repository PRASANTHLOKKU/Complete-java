package Arrays;

import java.util.Arrays;
import java.util.Scanner;

// import java.util.Arrays;
// import java.util.Scanner;

public class T_Arrays {
    public static void main(String[] args) {
        // int[] Arr = new int[5];
        // System.out.println(Arr[0]);

        // String[] str = new String[5];
        // System.out.println(str[1]);
        // Scanner sc = new Scanner(System.in);
        // int[] arr = new int[5];

        // for(int i = 0; i < arr.length ; i++){
        //     System.out.println("Enter the " + i + " position of array: ");
        //     arr[i] = sc.nextInt();
        // } 
        // System.out.println(Arrays.toString(arr));

        // // for(int j = 0; j < arr.length; j++){
        // //     System.out.print(arr[j] + " ");
        // // }

        // String[] arr = new String[5];

        // for(int i = 0; i<arr.length; i++){
        //     arr[i] = sc.next();
        // }
        // System.out.println(Arrays.toString(arr));
        // sc.close();
        /*int[] num = new int[10];
        basic_input_array(num);*/

        int[][] num = new int[3][3];
        basic_2d_input(num);

        /*int[][] num = new int[3][];
        basic_2d_input2(num);*/
    }

    static void basic_input_array(int[] arr){

        Scanner in = new Scanner(System.in);

        for(int i = 0; i < arr.length; i++){
            arr[i] = in.nextInt();
        }
        for(int j = 0; j < arr.length; j++){
            System.out.print(arr[j]+ " ");
        }
        in.close();
    }

    static void basic_2d_input(int[][] arr){

        Scanner sc = new Scanner(System.in);
        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                arr[i][j] = sc.nextInt();
            }
        }
        
        // Method - 1
        /*for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }*/
        // Method - 2
        /*for(int[] n : arr){
            System.out.println(Arrays.toString(n));
        }*/

        sc.close();
    }

    static void basic_2d_input2(int[][] arr){
        Scanner sc = new Scanner(System.in);

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                arr[i][j] = sc.nextInt();
            }
        }

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
        sc.close();
    }
}
