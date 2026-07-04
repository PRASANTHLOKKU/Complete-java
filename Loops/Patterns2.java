package Loops;

public class Patterns2 {
    public static void main(String[] args){

        /* 1 1 1 1 1 1 
        1 0 0 0 0 1 
        1 0 0 0 0 1 
        1 0 0 0 0 1 
        1 0 0 0 0 1 
        1 1 1 1 1 1 */

        /* int  n = 6;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(i == 1 || j == 1 || i == n || j == n){
                    System.out.print("1 ");
                }else{
                    System.out.print("0 ");
                }
            }
            System.out.println();
        } */

        /* 
        * * * * * *
        *         *
        *         *
        *         *
        *         *
        * * * * * * 
        */

        // This is same as the above loop
        /* int n = 6;

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                if(i == 1 || j == 1 || i == 6 || j == 6){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        } */

        /* 
        01 02 03 04 05
        06 07 08 09 10
        11 12 13 14 15
        16 17 18 19 20
        21 22 23 24 25 */

        /* int count = 0;

        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j ++){
                System.out.printf("%02d ", ++count);
            }
            System.out.println();
        } */


        
    }
}
