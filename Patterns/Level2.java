package Patterns;

public class Level2 {
    public static void main(String[] args) {
        // pattern1();
        // pattern2();
        // pattern3();
        pattern4();
    }
    
    static void pattern1(){
        /*
        *****
        *****
        *****
        *****
        *****
        ***** */

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern2(){
        /*11111
        11111
        11111
        11111
        11111 */

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.print("1");
            }
            System.out.println();
        }
    }

    static void pattern3(){
        /*
        12345
        12345
        12345
        12345
        12345 */

        for(int i = 0; i < 5; i++){
            for(int j = 0; j < 5; j++){
                System.out.print(j + 1);
            }
            System.out.println();
        }
    }

    static void pattern4(){
        /*
        ABCDE
        ABCDE
        ABCDE
        ABCDE
        ABCDE */
        for(int i = 0; i < 5; i++){
            for(char j = 'A';  j <= 'E'; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }
}
