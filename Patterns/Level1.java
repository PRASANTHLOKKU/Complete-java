package Patterns;

public class Level1 {
    public static void main(String[] args) {
        /*A B C D E F G H I J
        Z Y X W V U T S R Q
        a b c d e f g h i j
        A C E G I K M O Q S U W Y*/

        for(char i = 'A'; i <= 'J'; i++){
            System.out.print(i + " ");
        }

        System.out.println();

        for(char a = 'Z'; a >= 'Q'; a--){
            System.out.print(a + "  ");
        }

        System.out.println();
        for(int i = 65; i <= 90; i++){
            if(i % 2 == 0){
                System.out.print(" ");
            }else{
                System.out.print((char)i + " ");
            }
        }
    }

    
    // public static void main(String[] args){
    //     /*int num = 5;
    //     // basic1(num);
    //     basic2(num);*/
    //     char c = 'a';
    //     basci4(c);
    // }

    // static void basic1(int num){
    //     for(int i = 1; i <= num; i++){
    //         System.out.print(i + " ");
    //     }
    // }

    // static void basic2(int num){
    //     for(int i = num; i > 0 ; i--){
    //         System.out.print(i + " ");
    //     }
    // }

    // static void basic3(char c){
    //     for(char i = c; i <= 'E'; i++){
    //         System.out.print(i + " ");
    //     }
    // }

    // static void basci4(char c){
    //     for(char i = c; i <= 'e'; i++){
    //         System.out.print(i + " ");
    //     }
    // }

    
}
