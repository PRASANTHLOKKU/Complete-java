package Loops;

import java.util.Scanner;

public class while_loop {
    public static void main(String args[]){
        // int n = 0;

        // while(n < 5){
        //     System.out.println("hi");
        //     int m = 0;
        //     while(m<3){
        //         System.out.println("Hello");
        //         m++;
        //     }
        //     n++;
        // }

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter end number: ");
        int n = sc.nextInt();
        int start_num = 1;

        while(start_num <= n){
            System.out.println(start_num);
            start_num++;
        }
        sc.close();

    }
}
