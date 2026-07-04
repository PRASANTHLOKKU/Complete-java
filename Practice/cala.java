package Practice;

import java.util.Scanner;

class calculator{
    
    void add(int a, int b){
        System.out.println("Addition of two numbers is: " + (a + b));
    }

    // int add(int a, int b){
    //     return a + b;
    // }
}

public class cala{
    public static void main(String argd[]){

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num1 = sc.nextInt();

        System.out.print("Enter another number: ");
        int num2 = sc.nextInt();

        calculator calc = new calculator();
        calc.add(num1, num2);
        // int result =calc.add(num1, num2);
        // System.out.print("Addition of two numbers is: " + result);

        sc.close();
    }
}
