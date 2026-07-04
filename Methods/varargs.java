package Methods;

public class varargs {
    
    static void sum(int...numbers){
        int sum = 0;
        for(int num : numbers){
            sum = sum + num;
        }
        System.out.println(sum);
    }

    static void max(int... numbers){
        if(numbers.length == 0){
            System.out.println("Entered zero numbers");
        }else{
            int max = numbers[0];

            for(int i = 0; i < numbers.length; i++){
                if(numbers[i] > max){
                    max = numbers[i];
                }
            }
            System.out.println(max);
        }
        
    }
    public static void main(String[] args) {
        // sum(10,20,30,40,50,60,70,80,90,100);
        max();
        max(10,20,30);
        max(5,89,4,6,8,6,4564,4,2,54,5343,2,52,452,36,41,2,3,32,2,5798);
    }
}
