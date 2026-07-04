package Basics;

import java.util.Scanner;

public class fib {
    public static void main(String[] args){

        Scanner sc = new Scanner(System.in);
        System.out.print("Number of rows: ");
        int n = sc.nextInt();

        // upper part
        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= (n - row); col++){
                System.out.print(" ");
            }

            for(int star = 1; star <= row; star++){
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower part
        for(int row2 = 1; row2 < n; row2++){
            for(int col2 = 1; col2 <= row2; col2++){
                System.out.print(" ");
            }

            for(int star2 = 1; star2 <= (n - row2); star2++){
                System.out.print("* ");
            }
            System.out.println();
        }
        sc.close();
    }
    
}
