package Patterns;

public class Level4 {
    public static void main(String[] args) {
        pattern1();
        // pattern2();
        // pattern3();
    }

    static void pattern1(){
        /*
        *
        **
        ***
        ****
        ***** */

        for(int i = 0; i < 5; i++){
            for(int j = 0; j <= i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern2(){
        /*
        1
        12
        123
        1234
        12345 */

        for(int i = 1; i <= 5; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pattern3(){
        /*
        A
        AB
        ABC
        ABCD
        ABCDE */

        for(int i = 0; i < 5; i++){
            for(int j = 0; j <= i; j++){
                System.out.print((char)('A' + j));
            }
            System.out.println();
        }
    }
}
