package Patterns;

public class Level3 {
    public static void main(String[] args) {
        // pattern1();
        pattern2();
    }

    static void pattern1(){
        /*
        *******
        *******
        ******* */

        for(int row = 0; row < 3; row++){
            for(int col = 0; col < 7; col++){
                System.out.print("*");
            }
            System.out.println();
        }
    }

    static void pattern2(){
        /*
        1234567
        1234567
        1234567 */

        for(int i = 0; i < 3; i++){
            for(int j = 0; j < 7; j++){
                System.out.print(j + 1);
            }
            System.out.println();
        }
    }
}
