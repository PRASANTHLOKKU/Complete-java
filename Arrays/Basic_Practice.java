package Arrays;

import java.util.Arrays;

public class Basic_Practice {
    public static void main(String[] args) {

        /*
        int arr[] = {5,9,6,10,12,7,3,5,4,2};
        // Left rotation
        int temp = arr[0];

        System.out.println("Before rotating an array: ");
        printArray(arr);
        for(int i = 0; i < (arr.length - 1); i++){
            arr[i] = arr[ i + 1];
        }
        arr[arr.length - 1] = temp;

        System.out.println();
        System.out.println("After rotating an array: ");
        printArray(arr);

        // Right rotation
        int temp = arr[arr.length - 1];

        for(int i = (arr.length - 1); i > 0; i--){
           arr[i] = arr[i - 1];
        }
        arr[0] = temp;
        printArray(arr);*/

        // Inserting an element;
        /*int index = 3;
        int value = 8;

        int arr[] = new int[10];
        arr[0] = 5;
        arr[1] = 9;
        arr[2] = 6;
        arr[3] = 10;
        arr[4] = 12;
        arr[5] = 17;

        for(int i = 6; i >=3; i--){
            arr[i] = arr[i - 1];
            if(i == index){
                arr[i] = value;
            }
        }
        printArray(arr);*/

        // Deleting an element

        /*int index = 2;

        int arr[] = new int[10];
        arr[0] = 5;
        arr[1] = 9;
        arr[2] = 6;
        arr[3] = 10;
        arr[4] = 12;
        arr[5] = 17;

        for(int i = index; i < 5; i++){
            arr[i] = arr[i + 1];
        }

        System.out.print("{ ");
        for(int i = 0; i < 5; i++){
            System.out.print(arr[i]);
            if(i < 4){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
        */

        // Copying array elements in another array

        /*int[] arr = {6,89,5,8,9,5,5,5,655,56655566,464,6,64};

        int[] arr2 = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            arr2[i] = arr[i];
        }
        for(int ele : arr2){
            System.out.print(ele + " ");

        }*/

        // Reverse copying an array

        /*int[] arr = {8,6,10,9,2,15,7,13,14,11};
        int[] arr2 = new int[arr.length];

        System.out.println("Before reversing the array: ");
        printArray(arr);
        System.out.println();

        for(int i = 0; i < arr.length; i++){
            arr2[i] = arr[arr.length - 1 - i];
        }

        printArray(arr2);*/

        // Increasing the size of array

        int[] a = {8,6,10,9,2};
        int[] b = new int[2 * a.length];

        for(int i = 0; i < a.length; i++){
            b[i] = a[i];
        }
        System.out.print("{ ");
        for(int j = 0; j < a.length; j++){
            System.out.print(b[j]);
            if(j < a.length - 1 ){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }
    static void printArray(int arr[]){
        System.out.print("{ ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < arr.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }
}
