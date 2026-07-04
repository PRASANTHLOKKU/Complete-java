package Loops;

import java.util.Scanner;

public class do_while {
    public static void main(String args[]){
        // int i = 1;

        // do{
        //     System.out.println(i);
        //     i++;
        // }while(i<6);

        // Find the largest of the 3 numbers

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value of num_1: ");
        int num_1 = sc.nextInt();
        System.out.println("Enter the value of num_2: ");
        int num_2 = sc.nextInt();
        System.out.println("Enter the value of num_3: ");
        int num_3 = sc.nextInt();

        if(num_1 > num_2 && num_1 > num_3){
            System.out.println(num_1 + " is greater number");
        }else if(num_2 > num_1 && num_2 > num_3){
            System.out.println(num_2 + " is greater number");
        }else{
            System.out.println(num_3 + " is greater number");
        }

        // int max = num_1;

        // if(num_2 > max){
        //     max = num_2;
        // }

        // if(num_3 > max){
        //     max = num_3;
        // }

        // System.out.println(max);







        sc.close();
    }
}
