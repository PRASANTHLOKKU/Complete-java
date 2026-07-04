package Loops;

public class Patterns {
    public static void main(String[] args) {

        /*
         * * * * *
         * * * *
         * * * *
         * * * *
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print("* ");
            }
            System.out.println();
        } */

        /*
         * * * * * *
         * * * * *
         * * * * *
         */

        /* for (int i = 1; i <= 3; i++) {
            for (int j = 1; j <= 5; j++) {
                System.out.print("* ");
            }
            System.out.println();
        } */

        /*
         * 1 1 1 1
         * 1 1 1 1
         * 1 1 1 1
         * 1 1 1 1
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 4; j++) {
                System.out.print(1 + " ");
            }
            System.out.println();
        } */

        /*
         * *
         * *
         * * *
         * * * *
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        } */

        /*
         * * * *
         * * *
         * *
         *
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        } */

        /*
         * 1
         * 2 2
         * 3 3 3
         * 4 4 4 4
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        } */

        /*
         * 1
         * 1 2
         * 1 2 3
         * 1 2 3 4
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        } */

        /*
         * 1 2 3 4
         * 1 2 3
         * 1 2
         * 1
         */

        /* for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= 5 - i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        } */

        /*
         * 1
         * 2 3
         * 4 5 6
         * 7 8 9 10
         */

        /* int count = 0;
        for (int i = 1; i <= 4; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(++count + " ");
            }
            System.out.println();
        } */

      /*    *
          * *
        * * *
      * * * * */

        /* for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= 4; j++){
                if((i + j) > 4){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        } */

        /* 
        * * * *
        * * *
        * * 
        * 
        */

        /* for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= 4; j++){
                if((i + j) <= 5){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        } */

        /* 
        * * * *
          * * *
            * *
              * 
        */
       /* for(int i = 1; i <= 4; i++){
        for(int j = 1; j <= 4; j++){
            if(j >= i){
                System.out.print("* ");
            }else{
                System.out.print("  ");
            }
        }
        System.out.println();
       }  */


              /* 
              *
            * * *
          * * * * *
        * * * * * * * 
        */

        /* for(int i = 1; i <= 4; i++){
            for(int j = 1; j <= (4 - i); j++){
                System.out.print("  ");
            }
            for(int k = 1; k <= (2*i) - 1; k++){
                System.out.print("* ");
            }
            System.out.println();
        } */

        /* 
        * * * * * * *
          * * * * *
            * * *
              * 
              */
        /* int n = 4;
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i - 1; j++){
                System.out.print("  ");
            }
            for(int k = 1; k <= (2*(n - i) + 1); k++){
                System.out.print("* ");
            }
            System.out.println();
        } */

         /*   
            *
           * *
          * * *
           * *
            *
             */
        
        
         
        
    }
}
