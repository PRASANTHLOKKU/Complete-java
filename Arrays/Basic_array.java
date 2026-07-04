package Arrays;

import java.util.Scanner;

public class Basic_array {
    public static void main(String[] args){

        // basic_print();
        // basic_reverse();
        // sum_of_arrays();
        // search_element();
        // max_number();
        // small_number();
        second_largest();
        // rotating_array();
        // left_rotating_array();
        // inserting_element();
    }

    static void basic_print(){

        int a[] = {554,698,5545,64,4};

        for(int i =0; i < a.length; i++){
            System.out.println("Element in the "+ i +" index is: "+ a[i]);
        }
    }

    static void basic_reverse(){

        int a[] = {8844,64,664,9,64,898};

        for(int i = (a.length - 1); i >=0; i--){
            System.out.print(a[i]);

            for(int j = 0; j < 1; j++){
                System.out.print(",");
            }
        }
    }

    // sum of all elements
    static void sum_of_arrays(){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the size of the array: ");
        int size = sc.nextInt();

        int arr[] = new int[size];

        for(int i = 0; i < size; i++){
            arr[i] = sc.nextInt();
        }

        System.out.print("You entered: ");
        System.out.print("[ ");
        for(int j = 0; j < arr.length; j++){
            System.out.print(arr[j]);

            if(j < arr.length - 1){
                System.out.print(",");
            }
        }
        System.out.print(" ]");
        System.out.println();

        int sum = 0;
        for(int k = 0; k < arr.length; k++){

            sum = sum + arr[k];
        }
        System.out.print("Total sum : " + sum);
        sc.close();
    }

    // Search an element
    static void search_element(){

        int arr[] = {25,2,4,9,0,3,254,33,97,2,89,36,4,2,5,5};

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the element you want to search: ");
        int search_ele = sc.nextInt();
        boolean found = false;

        for(int i = 0; i < arr.length; i++){
            if(search_ele == arr[i]){
                System.out.println("Element found at " + i + " index");
                found = true;
            }
        }

        if(!found){
            System.out.println("Element not found");
        }

        sc.close();
    }

    // Find maximum element
    static void max_number(){

        int arr[] = {9985,85,98,62,9,352,944,6997,321,994,854,65654,89};

        Scanner sc = new Scanner(System.in);
        int max_num = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(max_num < arr[i]){
                max_num = arr[i];
            }
        }
        System.out.println("Largest number in the array is: " + max_num);
        sc.close();
    }

    // Smallest element
    static void small_number(){

        int arr[] = {64,8998,565,898944,564,5,65,650,65,65,5,65,0};

        int small_num = arr[0];

        for(int i = 1; i < arr.length;i++){
            if(small_num > arr[i]){
                small_num = arr[i];
            }
        }
        System.out.println("smallest number in the array is: " + small_num);
    }

    // Second largest element

    static void second_largest(){

        int arr[] = {64,8998,565,898944,564,5,65,650,65,65,5,65,0};

        int max,second_max;

        if(arr[0] > arr[1]){
            max = arr[0];
            second_max = arr[1];
        }else{
            max = arr[1];
            second_max = arr[0];
        }

        if(arr.length < 2){
            return;
        }
        
        for(int i = 2; i < arr.length; i++){
            if(arr[i] > max){
                second_max = max;
                max = arr[i];
            }else if(arr[i] > second_max && arr[i] != max){
                second_max = arr[i];
            }
        }

        System.out.println("Largest number in the array is: " + max);
        System.out.println("Second largest number in the array is: " + second_max);
   
    }
    
    static void rotating_array(){

        int arr[] = {5,9,6,10,12,7,3,5,4,2};

        System.out.println("Array before rotating: ");

        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);

            if(i < arr.length - 1){
                System.out.print(",");
            }
        }
        System.out.println();

        int temp = arr[0];

        for(int i = 0; i < (arr.length -1); i++){
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = temp;

        System.out.println("Array after rotating: ");
        for(int j = 0; j < arr.length; j++){
            System.out.print(arr[j]);

            if(j < (arr.length - 1)){
                System.out.print(",");
            }
        }
    }

    static void left_rotating_array(){
        int arr[] = {5,9,6,10,12,7,3,5,4,2};

        System.out.println("Array before rotating: ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < (arr.length - 1)){
                System.out.print(",");
            }
        }
        System.out.println();

        int temp = arr[arr.length - 1];
        System.out.println("Array after rotating: ");
        for(int j = (arr.length - 1); j > 0; j--){
            arr[j] = arr[j - 1];
        }
        arr[0] = temp;

        for(int k = 0; k < arr.length; k++){
            System.out.print(arr[k]+ " ");
        }
    }

    static void inserting_element(){
        int arr[] = new int[10];

        arr[0] = 4;
        arr[1] = 9;
        arr[2] = 6;
        arr[3] = 65;
        arr[4] = 16; 
        arr[5] = 3;

        int n = 6;
        int index = 3;
        int value = 15;

        for(int i = n; i > index; i--){
            arr[i] = arr[i - 1];
        }
        arr[index] = value;

        for(int j = 0; j <= n; j++){
            System.out.print(arr[j]);

            if(j < n){
                System.out.print(", ");
            }
        }
    }

    // Deleting an element

    static void deleting_element(){

        int arr[] = new int[10];
        
        arr[0] = 4;
        arr[1] = 9;
        arr[2] = 6;
        arr[3] = 65;
        arr[4] = 16; 
        arr[5] = 3;

        // int index = 3;

        

        
    }
}
