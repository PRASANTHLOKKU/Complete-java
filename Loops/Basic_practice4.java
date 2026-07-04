package Loops;

public class Basic_practice4 {
    public static void main(String[] args) {
        int num = 159;

        int temp = num;
        int count = 0;
        while(temp > 0){
            temp = temp / 10;
            count++;
        }
        System.out.println(count);

        int reverse = 0;
        for(int i = 0; i < count; i++){
            int digit = num % 10;
            System.out.println(digit);
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        System.out.println(reverse);
    }
    
}
