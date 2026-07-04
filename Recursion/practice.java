package Recursion;

public class practice {

    public static void main(String[] args){
        // fun(5);
        System.out.println(fun(5));
    }

    // static void fun(int n){
    //     if(n > 0){
    //         fun(n - 1);
    //         System.out.println(n);
    //     }
    // }

    // print numbers 1 to 5
    // static void fun(int n){
    //     if(n <= 5){
    //         System.out.print(n + " ");
    //         fun(n + 1);
    //     }
    // }

    // static void fun(int n){
    //     if(n > 5){
    //         return;
    //     }
    //     System.out.print(n + " ");
    //     fun(n + 1);
    // }

    // Print 5 to 1

    // static void fun(int n){
    //     if(n == 0){
    //         return;
    //     }
    //     System.out.print(n + " ");
    //     fun(n - 1);
    // }

    // Sum of numbers

    static int fun(int num){
        if(num == 1 ){
            return 1;
        }

        return num +  fun(num - 1);
    }
}
