package Problems;

public class evenDigitCount {
    public static void main(String[] args) {
        int[] num = {12,345,2,6,7896};
        digitCount(num);
    }

    static void digitCount(int[] num){

         int number_count = 0;
        for(int i = 0; i < num.length; i++){
            int number = num[i];
            int temp = number;
            int count = 0;
           

            while(temp > 0){
                temp = temp / 10;
                count++;
            }

            if(count % 2 == 0){
                number_count++;
            }
        }
        System.out.println(number_count);
    }
}
