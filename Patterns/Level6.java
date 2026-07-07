package Patterns;

public class Level6 {
    public static void main(String[] args) {
        pattern1(5);
    }

    static void pattern1(int num) {
        /*
             *
            **
           ***
          ****
         *****
         */
        for(int i = 1; i <= num; i++){
            for(int j = 1; j <= num; j++){
                if((i + j) > num){
                    System.out.print("*");
                }else{
                    System.out.print("");
                }
            }
            System.out.println();
        }
    }
}
