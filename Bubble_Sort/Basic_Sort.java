package Bubble_Sort;

import java.util.Arrays;

public class Basic_Sort {
    public static void main(String[] args) {
        int[] arr = {5, 3, 4, 1, 2};
        bubblesort(arr);
        System.out.println(Arrays.toString(arr));
    }

    static void bubblesort(int[] arr){
        for(int i = 0; i < arr.length - 1; i++){
            for(int j = 1; j < arr.length - i; j++){
                if(arr[j] < arr[j - 1]){
                    int temp = arr[j];
                    arr[j] = arr[j - 1];
                    arr[ j - 1] = temp;
                }
            }
        }
    }
}
