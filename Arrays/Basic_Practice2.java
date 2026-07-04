package Arrays;

public class Basic_Practice2 {
    public static void main(String[] args){
        int[] arr = {5,9,6,10,12,7,3,5,4,2};
        // print_elements(arr);
        // reverse_array(arr);
        // sum_of_elements(arr);
        // average(arr);
        // largest_element(arr);
        // smallest_element(arr);
        // even_elements(arr);
        // odd_elements(arr);
        // find_number(arr, 5);
        // even_index_elements(arr);
        // odd__index_elements(arr);
        // count_appearance(arr, 2);
        // rotate_array(arr);
        // swap(arr);
        // left_rotate(arr);
        right_rotate(arr);
    }

    // Print all elements of array
    static void print_elements(int[] arr){

        System.out.print("{ ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < arr.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }

    // Print array in reverse order
    static void reverse_array(int[] arr){
        int[] rev = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            rev[i] = arr[arr.length - 1 - i];
        }

        System.out.println("Reverse of the array is: ");
        System.out.print("{ ");
        for(int j = 0; j < arr.length; j++){
            System.out.print(rev[j]);
            if(j < arr.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }

    // Find the sum of all elements
    static void sum_of_elements(int[] arr){

        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }

        System.out.println("Sum of the elements in the array is : " + sum);
    }

    // Find the average of elements
    static void average(int[] arr){

        int sum = 0;
        for(int i = 0; i < arr.length; i++){
            sum = sum + arr[i];
        }

        double avg = (double)sum / arr.length;
        System.out.println("Average is: " + avg);
    }

    // Find the largest element
    static void largest_element(int[] arr){

        int largest = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(largest < arr[i]){
                largest = arr[i];
            }
        }
        System.out.println("Largest element in the array is : " + largest);
    }

    // Find the smallest element
    static void smallest_element(int[] arr){
        
        int smallest = arr[0];

        for(int i = 1; i < arr.length; i++){
            if(smallest > arr[i]){
                smallest = arr[i];
            }
        }
        System.out.println("Smallest element in the array is : " + smallest);
    }

    // Count how many elements are even
    static void even_elements(int[] arr){

        int even = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 == 0){
                even++;
            }
        }
        System.out.println("Total even numbers present in the array is: " + even);

    }

    static void odd_elements(int[] arr){

        int odd = 0;
        for(int i = 0; i < arr.length; i++){
            if(arr[i] % 2 != 0){
                odd++;
            }
        }
        System.out.println("Total odd numbers present in the array is: " + odd);
    }

    // Find the index of a given number
    static void find_number(int[] arr, int num){

        boolean status = false;

        for(int i = 0; i < arr.length; i++){
            if(num == arr[i]){
                System.out.println("Number found at index: " + i);
                status = true;
            }
        }
        if(!status){
            System.out.println("Number not found");
        }
    }

    // Print elements at even indexes
    static void even_index_elements(int[] arr){
        System.out.print("{ ");
        for(int i = 0; i < arr.length; i++){
            if(i % 2 == 0){
                System.out.print(arr[i] + " - ");
            }
        }
        System.out.print(" }");
    }

    // Print elements at odd indexes

    static void odd__index_elements(int[] arr){
        for(int i = 0; i < arr.length; i++){
            if(i % 2 != 0){
                System.out.print(arr[i] + " - ");
            }
        }
    }

    // Count how many times a number appears
    static void count_appearance(int[] arr, int num){
        
        int count = 0;

        for(int i = 0; i < arr.length; i++){
            if(num == arr[i]){
                count++;
            }
        }
        System.out.println(num + " number appeared " + count + " times in the array");
    }

    // Reverse an array (without using extra array)
    static void rotate_array(int[] arr){
        for(int i = 0; i < (arr.length / 2); i++){
            int temp = arr[i];
            arr[i] = arr[arr.length - i - 1];
            arr[arr.length - i - 1] = temp;
        }

        System.out.print("{ ");
        for(int j = 0; j < arr.length; j++){
            System.out.print(arr[j]);;
            if(j < arr.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }

    // Reverse an array (using extra array)
    static void reverse_array2(int[] arr){

        int[] rev = new int[arr.length];

        for(int i = 0; i < arr.length; i++){
            rev[i] = arr[arr.length - 1 - i];
        }

        System.out.print("{ ");
        for(int j = 0; j < arr.length; j++){
            System.out.print(rev[j]);
            if(j < arr.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }

    // Swap first and last element
    static void swap(int[] arr){

        int temp = arr[0];
        arr[0] = arr[arr.length - 1];
        arr[arr.length - 1] = temp;

        System.out.print("{ ");
        for(int i = 0; i < arr.length; i++){
            System.out.print(arr[i]);
            if(i < arr.length - 1){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }

    // Rotate array left by 1
    static void left_rotate(int[] arr){
        int temp = arr[0];

        for(int i = 0; i < arr.length - 1; i++){
            arr[i] = arr[i + 1];
        }
        arr[arr.length - 1] = temp;
        print_elements(arr);
    }

    // Rotate array right by 1

    static void right_rotate(int[] arr){

        int temp = arr[arr.length - 1];

        for(int i = arr.length - 1; i > 0; i--){
            arr[i] = arr[i - 1];
        }
        arr[0] = temp;

        print_elements(arr);
    }
}
