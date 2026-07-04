package Arrays;

public class practice2 {
    public static void main(String[] args){
        int arr[] = {64,8998,565,898944,564,5,65,650,65,65,5,65,0};

        int max = arr[0];
        int secondMax = arr[1];

        if(max > secondMax){
            max = arr[0];
            secondMax = arr[1];
        }else{
            secondMax = arr[0];
            max = arr[1];
        }

        for(int i = 2; i < arr.length; i++){
            if(arr[i] > max){
                secondMax = max;
                max = arr[i];
            }else if(arr[i] > secondMax && arr[i] != max){
                secondMax = arr[i];
            }
        }
        System.out.println("Second max is: " + secondMax);

    }
    
}
