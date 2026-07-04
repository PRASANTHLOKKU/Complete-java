package Loops;

import java.util.Scanner;

public class Basic_practice2 {
    // Display multiplication
    public static void main(String[] args) {

        /*
         * System.out.println("Basic multiplication code");
         * System.out.println("=========================");
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * 
         * for(int i = 1; i <= 10; i++){
         * // System.out.println(num + "x" + i + "=" + (num*i));
         * System.out.printf("%2d %2s %2d %2s %2d",num,"x",i,"=",(num*i));
         * System.out.println();
         * }
         * sc.close();
         */

        // Find sum of n numbers

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number to find the sum up to the number: ");
         * int num = sc.nextInt();
         * int sum = 0;
         * 
         * for(int i = 1; i <= num; i++){
         * sum = sum + i;
         * }
         * System.out.println("Total sum of the numbers is: " + sum);
         * sc.close();
         */

        // Find the factorial of n number

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.println("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * int fact = 1;
         * for(int i = 1; i <= num; i++){
         * fact = fact * i;
         * }
         * System.out.println("Factorial of the number is: "+ fact);
         * 
         * sc.close();
         */

        // Display Digits

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * while(num >0){
         * int rem = num % 10;
         * System.out.println(rem);
         * num = num /10;
         * 
         * }
         * sc.close();
         */

        // Count digits of a number

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number:");
         * int num = sc.nextInt();
         * 
         * int count = 0;
         * while(num > 0){
         * num = num / 10;
         * count++;
         * }
         * System.out.println(count);
         */

        // Find a number Armstrong ot not
        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * // String Len = Integer.toString(num);
         * 
         * // Find how many digits are there
         * int length = 0;
         * int temp =num;
         * while(temp > 0){
         * temp = temp / 10;
         * length++;
         * }
         * System.out.println(length);
         * 
         * // Find the sum of digits
         * int original_num = num;
         * 
         * int sum = 0;
         * while(num > 0){
         * int total = 1;
         * int digit = num % 10;
         * for(int i = 1; i <= length; i++){
         * total = total * digit;
         * }
         * sum = total + sum;
         * num = num / 10;
         * }
         * System.out.println(sum);
         * 
         * if(original_num == sum){
         * System.out.println("It's a Armstrong number");
         * }else{
         * System.out.println("It's not a Armstrong number");
         * }
         * sc.close();
         */

        // Reverse a number

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * int reverse = 0;
         * while(num > 0){
         * int digit = num % 10;
         * reverse = reverse * 10 + digit;
         * num = num / 10;
         * }
         * System.out.println("Reverse of the given number: " + reverse);
         * sc.close();
         */

        // Palindrome number

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * int reverse = 0;
         * int temp = num;
         * while(temp != 0){
         * int digit = temp % 10;
         * reverse = reverse * 10 + digit;
         * temp = temp / 10;
         * }
         * System.out.println(reverse);
         * 
         * if(num == reverse){
         * System.out.println("Yes... It's a palindrome number.");
         * }else{
         * System.out.println("No.... It's not a palindrome number");
         * }
         * sc.close();
         */

        // Display a number in words even with tailing zero

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * String str = Integer.toString(num);
         * 
         * for (int i = 0; i < str.length(); i++) {
         * char c = str.charAt(i);
         * // System.out.println(c);
         * switch (c) {
         * case '0':
         * System.out.print("Zero ");
         * break;
         * case '1':
         * System.out.print("One ");
         * break;
         * case '2':
         * System.out.print("Two ");
         * break;
         * case '3':
         * System.out.print("Three ");
         * break;
         * case '4':
         * System.out.print("Four ");
         * break;
         * case '5':
         * System.out.print("Five ");
         * break;
         * case '6':
         * System.out.print("Six ");
         * break;
         * case '7':
         * System.out.print("Seven ");
         * break;
         * case '8':
         * System.out.print("Eight ");
         * break;
         * case '9':
         * System.out.print("Nine ");
         * break;
         * default:
         * System.out.println("Unknown input has entered");
         * }
         * }
         * sc.close();
         */

        // without using integer conversion

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int num = sc.nextInt();
         * 
         * int temp = num;
         * int length = 0;
         * 
         * if(num == 0){
         * System.out.println("Zero");
         * return;
         * }
         * 
         * if(num < 0){
         * System.out.print("Minus ");
         * num = -num;
         * }
         * 
         * while(temp != 0){
         * temp = temp / 10;
         * length++;
         * }
         * // System.out.println(length);
         * 
         * int divisor = 1;
         * for(int t = 1; t <length; t++){
         * divisor = divisor * 10;
         * }
         * // System.out.println(divisor);
         * 
         * int temp2 = num;
         * for(int i = 0; i < length; i++){
         * int digit = temp2 / divisor;
         * switch(digit){
         * case 0:
         * System.out.print("Zero ");
         * break;
         * case 1:
         * System.out.print("One ");
         * break;
         * case 2:
         * System.out.print("Two ");
         * break;
         * case 3:
         * System.out.print("Three ");
         * break;
         * case 4:
         * System.out.print("Four ");
         * break;
         * case 5:
         * System.out.print("Five ");
         * break;
         * case 6:
         * System.out.print("Six ");
         * break;
         * case 7:
         * System.out.print("Seven ");
         * break;
         * case 8:
         * System.out.print("Eight ");
         * break;
         * case 9:
         * System.out.print("Nine ");
         * break;
         * }
         * temp2 = temp2 % divisor;
         * divisor = divisor / 10;
         * 
         * }
         * 
         * sc.close();
         */

        // Display arithmetic progression series
        // ex: 2,4,6,8,10,12.......

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter the number: ");
         * int num = sc.nextInt();
         * System.out.print("Enter the difference between the numbers: ");
         * int difference = sc.nextInt();
         * System.out.print("Enter the number to display the series of numbers:");
         * int num_series = sc.nextInt();
         * 
         * int sum = num;
         * 
         * for(int i = 0; i < num_series; i++){
         * System.out.print(sum);
         * if(i != num_series-1){
         * System.out.print(", ");
         * }
         * sum = sum + difference;
         * }
         * sc.close();
         */

        // Display geometric progression
        // ex: 5,10,20,40,80........

        /*
         * Scanner sc = new Scanner(System.in);
         * System.out.print("Enter a number: ");
         * int start_num = sc.nextInt();
         * System.out.print("Enter the common ratio b/w the numbers: ");
         * int ratio = sc.nextInt();
         * System.out.print("Enter how many numbers in the series to print: ");
         * int series = sc.nextInt();
         * 
         * int current = start_num;
         * for(int i = 0; i <series; i++){
         * System.out.print(current);
         * if(i != series - 1){
         * System.out.print(", ");
         * }
         * current = current * ratio;
         * }
         * sc.close();
         */

        // Fibonacci series

        int pre_num = 0;
        int current_num = 1;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the number to print the series:");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                System.out.print(pre_num);
            } else if (i == 1) {
                System.out.print(current_num);
            } else {
                int next = pre_num + current_num;
                System.out.print(next);

                pre_num = current_num;
                current_num = next;
            }
            if (i != n - 1) {
                System.out.print(", ");
            }
        }
        sc.close();
    }
}
