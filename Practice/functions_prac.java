package Practice;

import java.util.Scanner;

// import java.util.Scanner;

// public class functions_prac {
// public static void main(String[] args) {
// String message = greet();
// System.out.println(message);
// }

// public static String greet() {
// String text = "Welcome to codeZ";
// return text;
// }

// Swap two numbers

// public static void main(String args[]){
// swap(10,20);
// }

// static void swap(int num1,int num2){
// System.out.println("Before swap \n\t value in num1 is: " + num1 + "\n\t Value
// in num2 is: " + num2);
// int temp = num1;
// num1 = num2;
// num2 = temp;

// System.out.println("After swap \n\t value in num1 is: " + num1 + "\n\t Value
// in num2 is: " + num2);

// }

// Another method without using another variable

// public static void main(String[] args) {
//     int num1 = 10;
//     int num2 = 20;
//     System.out.println("Before swap \n\t value in num1 is: " + num1 + "\n\t Value in num2 is: " + num2);

//     num1 = num1 + num2;
//     num2 = num1 - num2;
//     num1 = num1 - num2;
//     System.out.println("Before swap \n\t value in num1 is: " + num1 + "\n\t Value in num2 is: " + num2);

// }

// static int x = 34;
// public static void main(String args[]){
//     System.out.println(x);
//     int x = 8;
//     System.out.println(x);
//     fun();
// }
// static void fun() {
//     System.out.println(x);
// }

// }

// Example for static method

// class car{
//     static void display(){
//         System.out.println("This is a demo");
//     }
// }

// public class functions_prac{
//     public static void main(String args[]){

//         car.display();
//     }
// }

// Example for non static method

// class test {
//     void show() {
//         System.out.println("This is for practice");
//     }
// }

// public class functions_prac {
//     public static void main(String args[]) {
//         test obj = new test();
//         obj.show();
//     }
// }

// Instant or Non-static class

// class students{
//     int id;
//     void data(){
//         System.out.println("student id is: " + id);
//     }
// }

// public class functions_prac{
//     public static void main(String args[]){
//         students s1 = new students();
//         s1.id = 34;
//         s1.data();
//     }
// }

// Without using variable length arguments

// class test{

//     static int sum(int numbers[]){
//         int total = 0;
//         for(int num:numbers){
//             total += num;
//         }
//         return total;
//     }

//     public static void main(String[] args) {
//         int n[] = {1,9,2,8,7,3,6,4,5,5};
//         int result = sum(n);
//         System.out.print(result);
//     }
// }

// USing varargs

// class test{
//     static int sum(int...v){
//         int total = 0;
//         for(int num:v){
//             total += num;
//         }
//         return total;
//     }

//     static int mul(int...m){
//         int total = 1;
//         for(int num:m){
//             total *= num;
//         }
//         return total;
//     }

//     public static void main(String[] args) {
//         System.out.println("Sum is: " + sum(8,2,1,9,3,7,4,6,5,5));
//         System.out.println("Sum is: " + sum(2,4,6,8,10));
//         System.out.println("Multiple is: " + mul(1,2,3,4,5,6,7,8,9));
//     }
// }

// class prime{
//     static boolean prime_test(int num){
//         if(num <= 1){
//             return false;
//         }

//         for(int i = 2; i < num; i++){
//             if(num % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);
//         System.out.print("Enter a number: ");
//         int number = sc.nextInt();
//         System.out.println(prime_test(number));
//         sc.close();

//     }
// }

// check a number is prime until the use enters x or X

// class test{
//     static boolean is_Prime(int number){

//         if(number <= 1){
//             return false;
//         }

//         for(int i =2; i < number; i++){
//             if(number % i == 0){
//                 return false;
//             }
//         }
//         return true;
//     }

//     public static void main(String args[]){
//         Scanner sc = new Scanner(System.in);

//         while(true){
//             System.out.println("Enter a number or type X or x to exit:");
//             String s = sc.next();

//             if(s == "x" || s == "X"){
//                 break;
//             }
//             int num = Integer.parseInt(s);

//             System.out.println(is_Prime(num));

//         }
//         sc.close();
//     }
// }

// Print all the 3 digit armstrong number

// first 3 digit number is - 100
// last 3 digit number is - 999
// 1 - i need to break the number into digit
// 2 - i need to multiply the digits(after breaking the number) with its own digit by 3 times
// 3 - after that add them
// comare it with the original number to the aum of individual digits

// class test{
//     static void isArmstronf(int number){

//         int Original_Number = number;

//         int sum = 0;

//         while(number > 0){
//             int rem = number % 10;
//             number = number / 10;
//             sum = sum + rem*rem*rem;
//         }

//         if(Original_Number == sum){
//             System.out.println(Original_Number);
//         }

//     }
//     public static void main(String args[]){
//         for(int i = 100; i <= 999; i++){
//             isArmstronf(i);
//         }
//     }
// }

// verifyign it by using return type

// class test{
//     static boolean isArmstrong(int number){
//         int Original_number = number;
//         int total = 0;

//         while(number > 0){
//             int rem = number % 10;
//             number = number / 10;
//             total = total + rem*rem*rem;
//         }
//         return Original_number == total;
//     }

//     public static void main(String args[]){
//         // Scanner s = new Scanner(System.in);
//         // System.out.print("Enter a number: ");
//         // int num = s.nextInt();

//         // boolean result =isArmstrong(num);
//         // System.out.println(result);

//         // s.close();

//         for(int i = 100; i <1000; i++){
//             System.out.println(isArmstrong(i));
//         }
//     }
// }

class test{
    static void isArmstrong(int number){
        int Original_number = number;
        int temp = number;
        int count = 0;
        int total = 0;

        // count number of digits
        while(temp > 0){
            temp = temp / 10;
            count++;
        }

        // Logic

        while(number > 0){
            int rem = number % 10;
            int power = 1;
            for(int i = 1; i <= count; i++){
                power = power * rem;
            }
            total = total + power;
            number = number / 10;
        }

        if(Original_number == total){
            System.out.println(Original_number + " is an armstrong number");
        }else{
            System.out.println(Original_number + " is not an armstrong number");
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        isArmstrong(num);
        sc. close();
    }
}