package Practice;

// import java.util.Scanner;

// import java.util.Scanner;

// public class practice {
//     // int x;

//     // public static void main(String args[]){
//     //     practice obj = new practice();
//     //     System.out.println(obj.x);
//     // }

//     // public static void main(String args[]){
//         // int number = 10;
//         // System.out.println(number);
//         // number = 20;
//         // System.out.println(number);
//     // }

//     // int i;
//     // char c;
//     // float f;
//     // double d;
//     // String s;
//     // boolean b;
//     // public static void main(String args[]){
//     //     practice obj = new practice();

//     //     System.out.println(obj.i);
//     //     System.out.println(obj.c);
//     //     System.out.println(obj.f);
//     //     System.out.println(obj.d);
//     //     System.out.println(obj.s);
//     //     System.out.println(obj.b);
//     // }

//     // public static void main(String args[]){
//     //     // System.out.println("Int min value: " + Integer.MIN_VALUE);
//     //     // System.out.println("Int max value: " + Integer.MAX_VALUE);

//     //     int x = 9;

//     //     System.out.println("Actual value: " + x);

//     //     int y = x++;
//     //     System.out.println("Post increment: " + y);
//     //     System.out.println("Value of x is: " + x);

//     //     System.out.println("=======================");

//     //     int a = 8;

//     //     System.out.println("Actual value: " + a);

//     //     int b = a--;
//     //     System.out.println("Post decrement: " + b);
//     //     System.out.println("Value of a is: " + a);
//     // }

//     // public static void main(String args[]){

//     //     // case 1
//     //     String s = "Hello";
//     //     s.concat("Prasanth"); // is not added to s
//     //     System.out.println(s);

//     //     // case 2
//     //     String n = "Hello";
//     //     n = n.concat(" Prasanth");
//     //     System.out.println(n);

//     // }

//     //constructor

//     class student{
//         int id;
//         String name;

//         student(){
//             id = 034;
//             name = " Prasanth";
//         }

//         void display(){
//             System.out.println("Student name is: " + name + "and student id is: " + id);
//         }

//         public static void main(String args[]){
//             student stu = new student();
//             stu.display();

//         }
//     }
// }

public class practice {
    public static void main(String args[]) {
        // Using for loop
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the value of n: ");
        // int n = sc.nextInt();

        // int prev_num = 0;
        // int current = 1;
        // System.out.println(prev_num);
        // System.out.println(current);

        // for (int i = 2; i <= n; i++) {
        // int next = prev_num + current;
        // System.out.println(next);
        // prev_num = current;
        // current = next;
        // }

        // sc.close();

        // Using while loop

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the vale of n: ");
        // int n = sc.nextInt();

        // int current = 1;
        // int previous = 0;
        // System.out.println(previous);
        // System.out.println(current);

        // int count = 2;

        // while(count <= n){
        // int next = current + previous;
        // System.out.println(next);
        // count++;
        // previous = current;
        // current = next;
        // }
        // sc.close();

        // Print the nth fibb number

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter the value of n:");
        // int n = sc.nextInt();

        // int current = 1;
        // int previous = 0;
        // int count = 2;

        // while(count <= n){
        // int reg = current;
        // current = current + previous;
        // previous = reg;
        // count++;
        // }
        // System.out.println(current);

        // sc.close();

        // Count a specific digit.... how many times it has repeated
        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int number = sc.nextInt();
        // System.out.print("Enter a digit that you need to find: ");
        // int specific_num = sc.nextInt();
        // int count = 0;

        // while(number > 0){
        // int digit = number % 10;
        // if(digit == specific_num){
        // count++;
        // }
        // number = number / 10;
        // }
        // System.out.println(count);

        // sc.close();

        // Reverse of a number

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a number: ");
        // int number = sc.nextInt();
        // int reverse = 0;

        // while(number > 0){
        // int digit = number % 10;
        // reverse = reverse * 10 + digit;
        // number = number / 10;
        // }
        // System.out.println(reverse);

        // sc.close();

        // Design a calculator until x or X is entered

        // Scanner sc = new Scanner(System.in);
        // int ans = 0;

        // while(true){
        // System.out.print("Enter a operator: ");
        // char ch = sc.next().trim().charAt(0);

        // if(ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%'){
        // System.out.print("Enter a number: ");
        // int number_1 = sc.nextInt();
        // System.out.print("Enter another number: ");
        // int number_2 = sc.nextInt();

        // if(ch == '+'){
        // ans = number_1 + number_2;
        // }
        // if(ch == '-'){
        // ans = number_1 - number_2;
        // }
        // if(ch == '*'){
        // ans = number_1 * number_2;
        // }
        // if(ch == '/'){
        // if(number_2 != 0){
        // ans = number_1 / number_2;
        // }
        // }
        // if(ch == '%'){
        // ans = number_1 % number_2;
        // }
        // }else if(ch == 'X' || ch == 'x'){
        // break;
        // }else{
        // System.out.println("Invalid operator!!!");
        // }
        // System.out.println("The total of number_1 " + ch + " number_2 is: " + ans);
        // }

        // sc.close();

        // improved version

        // Scanner sc = new Scanner(System.in);
        // int ans = 0;

        // while (true) {
        //     System.out.print("Enter a operator: ");
        //     char ch = sc.next().trim().charAt(0);

        //     if (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%') {

        //         System.out.print("Enter a number: ");
        //         int number_1 = sc.nextInt();
        //         System.out.print("Enter another number: ");
        //         int number_2 = sc.nextInt();

        //         if (ch == '+') {
        //             ans = number_1 + number_2;
        //         } else if (ch == '-') {
        //             ans = number_1 - number_2;
        //         } else if (ch == '*') {
        //             ans = number_1 * number_2;
        //         } else if (ch == '/') {
        //             if (number_2 != 0) {
        //                 ans = number_1 / number_2;
        //             } else {
        //                 System.out.println("Error!!!! Division by zero is not allowed");
        //             }
        //         } else if (ch == '%') {
        //             ans = number_1 % number_2;
        //         }
        //         System.out.println(ans);
        //     }else if(ch == 'X' || ch == 'x'){
        //         System.out.println("Claculator exited.");
        //         break;
        //     }else{
        //         System.out.println("Invalid operator!!!!");
        //     }
        // }
        // sc.close();

        

        






    }
}