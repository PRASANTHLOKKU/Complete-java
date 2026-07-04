
/*
    LEVEL 1 – Basic (Foundation Building)

    Find the largest element in an array

    Find the smallest element

    Find the sum of all elements

    Find the average of elements

    Count even numbers

    Count odd numbers

    Search an element (Linear Search)

    Reverse an array

    Print elements in reverse order

    Find the index of a given element


    🟡 LEVEL 2 – Intermediate (Logic Building)

    Find second largest element

    Find second smallest element

    ===================================

    Find third largest element

    Find third smallest element

    Find maximum difference (max - min)

    Check if array is sorted (ascending)

    Check if array is sorted (descending)

    Count frequency of a given element

    Remove duplicate elements (print unique elements)

    Print all duplicate elements

    🟠 LEVEL 3 – Pattern + Logical Thinking

    Move all zeros to end

    Move all negative numbers to beginning

    Separate even and odd numbers

    Find missing number (1 to n)

    Find common elements between two arrays

    Merge two arrays

    Check if two arrays are equal

    Rotate array left by 1

    Rotate array right by 1

    Rotate array left by k times

    🔴 LEVEL 4 – Strong Interview Level

    Find maximum subarray sum (Kadane’s logic)

    Find majority element (appears more than n/2 times)

    Find pair with given sum

    Find all pairs with given sum

    Find intersection of two arrays

    Find union of two arrays

    Find equilibrium index

    Find product of all elements except itself

    Find longest increasing subarray

    Check if array is palindrome

    🔥 BONUS (To Become Very Strong)

    Sort array without using predefined methods

    Implement Bubble Sort

    Implement Selection Sort

    Implement Insertion Sort

    Find kth largest element
*/
package Arrays;

import java.util.Arrays;
import java.util.Scanner;

// import java.util.Arrays;

public class Arrays_prac {

    static void Print_Elements(int[] Arr) {
        // for(int i = 0; i < Arr.length; i++){
        // System.out.print(Arr[i] + " ");
        // }
        System.out.println(Arrays.toString(Arr));
    }

    // Sum of elements in the array
    static void Sum_Of_Elements(int[] Arr) {
        int sum = 0;
        for (int i = 0; i < Arr.length; i++) {
            sum += Arr[i];
        }
        System.out.println("Sum of the numbers in the array is: " + sum);
    }

    // Find the large number
    static void Largest_Number(int[] Arr) {
        int Largest = Arr[0];

        for (int i = 1; i < Arr.length; i++) {
            if (Arr[i] > Largest) {
                Largest = Arr[i];
            }
        }
        System.out.println("Largest number in the array is: " + Largest);
    }

    // Finding the smallest number
    static void Smallest_Number(int[] Arr) {
        int smallest = Arr[0];

        for (int i = 1; i < Arr.length; i++) {
            if (Arr[i] < smallest) {
                smallest = Arr[i];
            }
        }
        System.out.println("Smallest number in the array is: " + smallest);
    }

    // Count even and odd numbers in the array
    static void Count_Even_And_Odd(int[] Arr) {
        int Even_Count = 0;
        int Odd_Count = 0;

        for (int i = 0; i < Arr.length; i++) {
            if (Arr[i] % 2 == 0) {
                Even_Count++;
            } else {
                Odd_Count++;
            }
        }
        System.out.println("Even number count is: " + Even_Count);
        System.out.println("Odd number count is: " + Odd_Count);
    }

    // Method - 1
    static void Reverse_Array(int[] Arr) {
        for (int i = Arr.length - 1; i >= 0; i--) {
            System.out.print(Arr[i] + " ");
        }
    }

    // Method - 2 -- Using while
    static void Reverse_Array_2(int[] Arr) {
        int Start = 0;
        int End = (Arr.length - 1);

        while (Start < End) {
            int temp = Arr[Start];
            Arr[Start] = Arr[End];
            Arr[End] = temp;

            Start++;
            End--;
        }

        for (int num : Arr) {
            System.out.print(num + " ");
        }
    }

    // Method - 3 -- Using for
    static void Reverse_Array_3(int[] Arr) {

        for (int i = 0; i < Arr.length / 2; i++) {
            int temp = Arr[i];
            Arr[i] = Arr[Arr.length - 1 - i];
            Arr[Arr.length - 1] = temp;
        }

        for (int num : Arr) {
            System.out.print(num + " ");
        }
    }

    // Method - 4 using for loop

    static void Reverse_Array_4(int[] Arr) {
        int[] Reverse = new int[Arr.length];

        for (int i = 0; i < Arr.length; i++) {
            Reverse[i] = Arr[Arr.length - 1 - i];
        }
        for (int rev : Reverse) {
            System.out.print(rev + " ");
        }
    }

    // Search an Element in the array

    static void Search_Element(int[] Arr) {

        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter an element: ");
        // int num = sc.nextInt();

        // for(int i = 0; i < Arr.length; i++){
        // if(Arr[i] == num){
        // System.out.println("Element found at index " + i);
        // return;
        // }
        // }
        // System.out.println("Element not found");
        // sc.close();

        // By using boolean

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter an element: ");
        int num = sc.nextInt();
        boolean found = false;

        for (int i = 0; i < Arr.length; i++) {
            if (Arr[i] == num) {
                System.out.println("Element found at index " + i);
                found = true;
            }
        }
        if (!found) {
            System.out.println("Element not found");
        }
        sc.close();
    }

    // Find the second largest number
    static void secondLargestNumber(int[] arr){

        // Finding the largest number
        int largestNumber = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] > largestNumber){
                largestNumber = arr[i];
            }
        }
        // System.out.println("Largest number is: " + largestNumber);

        // Find the smallest number
        int smallestNumber = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] < smallestNumber){
                smallestNumber = arr[i];
            }
        }

        // System.out.println("Smallest number is: " + smallestNumber);

        if(largestNumber == smallestNumber){
            System.out.println("Not possible to find the second highest number");
            return;
        }

        // random number
        int secondLargest = arr[0];
        for(int i = 0; i < arr.length; i++){
            if(arr[i] != largestNumber){
                secondLargest = arr[i];
                break;
            }
        }
        // System.out.println("Random number is: " + secondLargest);

        for(int i = 0; i < arr.length; i++){
            if(arr[i] < largestNumber && arr[i] > secondLargest){
                secondLargest = arr[i];
            }
        }
        System.out.println("second  largest number is: " + secondLargest);
    }

    // Find the second smallest number
    static void secondSmallestNumber(int[] arr){
        
        // first find the smallest number
        int smallestNumber = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] < smallestNumber){
                smallestNumber = arr[i];
            }
        }
        System.out.println("Smallest number is: " + smallestNumber);

        // finding the largest
        int largestNumber = arr[0];
        for(int i = 1; i <arr.length; i++){
            if(arr[i] > largestNumber){
                largestNumber = arr[i];
            }
        }
        System.out.println("Largest number  is: " + largestNumber);

        if(smallestNumber == largestNumber){
            System.out.println("Not possible to find the seond smallest number");
            return;
        }

        int secondSmallest = arr[0];
        for(int i = 1; i < arr.length; i++){
            if(arr[i] != smallestNumber){
                secondSmallest = arr[i];
                break;
            }
        }
        System.out.println("Random second number: " + secondSmallest);

        // Find the second smallest number
        for(int i = 0; i < arr.length; i++){
            if((arr[i] > smallestNumber) && (arr[i] < secondSmallest)){
                secondSmallest = arr[i];
            }
        }
        System.out.println("Second smallest number: " + secondSmallest);
    }


    // Largest digit in number
    static void largestDigit(int num){
        int largestDigit = 0;
        while(num > 0){
            int digit = num % 10;
            if(digit > largestDigit){
                largestDigit = digit;
            }
            num = num / 10;
        }
        System.out.println(largestDigit);
    }
    // Find third largest number
    

    public static void main(String[] args) {

        // int[] Num = { 1,2,3,4,5,6,7,8,9};

        // int[] Num = {-1,-2,-3,-4,-5,-6,-7,-8,-9};

        // int[] Num = {5,5,5,5,5,5,5,5};

        // int number = 654954;

        // Print_Elements(Num);

        // Sum_Of_Elements(Num);

        // Largest_Number(Num);

        // Smallest_Number(Num);

        // Count_Even_And_Odd(Num);

        // Reverse_Array(Num);

        // Reverse_Array_2(Num);

        // Reverse_Array_3(Num);

        // Reverse_Array_4(Num);

        // Search_Element(Num);

        // secondLargestNumber(Num);

        // secondSmallestNumber(Num);

        // largestDigit(number);
        

    }
}
