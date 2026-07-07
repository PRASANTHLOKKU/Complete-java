package Patterns;

public class Level5 {
    public static void main(String[] args){
        // pattern1(5);
        // pattern2(5);
        pattern3(5);
    }

    static void pattern1(int num){
        /*
        *****
        ****
        ***
        **
        * */

        for(int i = 0; i < num; i++){
            for(int j = 0; j < num - i; j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern2(int num){
        /*
        12345
        1234
        123
        12
        1 */

        for(int i = 0; i < num; i++){
            for(int j = 1; j <= num - i; j++){
                System.out.print(j);
            }
            System.out.println();
        }
    }

    static void pattern3(int num){
        /*
        ABCDE
        ABCD
        ABC
        AB
        A */

        for(int i = 0; i < num; i++){
            for(int j = 0; j < num - i; j++){
                System.out.print((char)('A' + j));
            }
            System.out.println();
        }
    }
}
