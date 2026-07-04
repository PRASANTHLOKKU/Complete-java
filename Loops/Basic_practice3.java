package Loops;

public class Basic_practice3 {
    public static void main(String[] args){
        // Basic for loop
        /*for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print("(" + i + "," + j + ") ");
            }
            System.out.println();
        }*/

        /*pattern
        1 2 3 4 5
        1 2 3 4 5
        1 2 3 4 5
        1 2 3 4 5
        1 2 3 4 5 */

        /*for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }*/

        /*
        1 1 1 1 1
        2 2 2 2 2
        3 3 3 3 3
        4 4 4 4 4
        5 5 5 5 5 */

        /*for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }*/

        /*
        2 3 4 5 6
        3 4 5 6 7
        4 5 6 7 8
        5 6 7 8 9
        6 7 8 9 10 */

        /*for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print((i + j) + " ");
            }
            System.out.println();
        }*/

        /*
        1 2 3 4 5
        6 7 8 9 10
        11 12 13 14 15
        16 17 18 19 20
        21 22 23 24 25 */

        /*int count = 0;
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                System.out.print(++count + " ");
            }
            System.out.println();
        }*/

        /*
        1
        1 2
        1 2 3
        1 2 3 4
        1 2 3 4 5 */

        /*for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }*/

        /*
        1
        2 3
        4 5 6
        7 8 9 10
        11 12 13 14 15 */

        /*int count = 0;
        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= i; j++){
                System.out.printf("%02d ",++count);
            }
            System.out.println();
        }*/

        /*
        1 2 3 4 5
        1 2 3 4
        1 2 3
        1 2 
        1 */

        /*for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= (5 - i) + 1; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }*/

        /*
        * * * * *
          * * * *
            * * *
              * *
                *
                 */

        /*for(int i = 1; i <= 5; i ++){
            for(int j = 1; j <= 5; j++){
                if(i <= j){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }*/

        /*
                *
              * *
            * * *
          * * * *
        * * * * * */

        for(int i =1; i <= 5; i++){
            for(int j = 1; j <= 5; j++){
                if((i+j) > 5){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }
}
