package Methods;

import java.util.Scanner;

public class basic5 {
    public static void main(String[] args) {
        // maximum(5, 564, 561);
        // minimum(0, 6554, 19);
        // even_odd(97987942);
        // eligibilityCheck(55);

        // int total = sum();
        // System.out.println("Total is: " + total);
        int[] nums = {12,345,2,6,7896};
        System.out.println(findNumbers(nums));
    }

    // Define two methods to print the maximum and the minimum number respectively among three numbers entered by the user.
    static void maximum(int num1, int num2, int num3){
        if((num1 > num2) && (num1 > num3)){
            System.out.println("Maximum number is: " + num1);
        }else if((num2 > num1) && (num2 > num3)){
            System.out.println("Maximum number is: " + num2);
        }else{
            System.out.println("Maximum number is: " + num3);
        }
    }

    static void minimum(int num1, int num2, int num3){
        if((num1 < num2) && (num1 < num3)){
            System.out.println("Minimum number is: " + num1);
        }else if((num2 < num1) && (num2 < num3)){
            System.out.println("Minimum number is: " + num2);
        }else{
            System.out.println("Minimum number is: " + num3);
        }
    }

    // Define a program to find out whether a given number is even or odd.
    static void even_odd(int num){
        if(num % 2 == 0){
            System.out.println("EVEN");
        }else{
            System.out.println("ODD");
        }
    }


    // A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is eligible to vote.
    static void eligibilityCheck(int age){
        // if(age < 18){
        //     System.out.println("Not eligible to vote");
        // }else{
        //     System.out.println("Eligible to vote");
        // }
        System.out.println(age < 18?"Not eligible to vote":"Eligible to vote");
    }

    // Write a program to print the sum of two numbers entered by user by defining your own method.
    static int sum(){
        int num1;
        int num2;
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the value of number 1: ");
        num1 = sc.nextInt();
        System.out.println("Enter the value of number 2: ");
        num2 = sc.nextInt();

        sc.close();
        return num1 + num2;
    }

    // static void square_root(int num){
    //     for(int i = 0; i <= num; i++){
    //         if(i * i == num){
    //             System.out.println("It's a perfect square root" + i);
    //             break;
    //         }

    //         if(i * i > num){
    //             int lowerSquareroot = i -1;
    //             int higherSquareroot = i;
                 
    //         }
    //     }
    // }

    // Find Numbers with Even Number of Digits

    static int findNumbers(int[] nums){
        int even = 0;

        for(int i = 0; i < nums.length; i++){
            int temp = nums[i];

            int count = 0;
            while(temp > 0){
                temp = temp / 10;
                count++; 
            }

            if(count % 2 == 0){
                even++;
            }
        }
        return even;
    }
}
