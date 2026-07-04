package Practice;

import java.util.Scanner;

class prog{
    public static boolean isPalindrome(int x ){

        if(x <= 0){
            return false;
        }else{
            int original_num = x;
            int reverse = 0; 

            while(x > 0){
                int digit = x % 10;
                reverse = reverse * 10 + digit;
                x = x / 10;
            }
            return original_num == reverse;
        }
    }

    public static void main(String args[]){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number: ");
        int num = sc.nextInt();
        System.out.println(isPalindrome(num));
        sc.close();
    }
}
