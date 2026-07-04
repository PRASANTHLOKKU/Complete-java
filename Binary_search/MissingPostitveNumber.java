package Binary_search;

public class MissingPostitveNumber {
    public static void main(String[] args) {
        int[] arr = {2, 3, 4, 7, 11};
        int k = 5;
        System.out.println(missingNumber(arr, k));


    }

    static int missingNumber(int[] arr, int k){
        for(int i = 0; i <= arr.length + k; i++){
            int count = 0;
            for(int num : arr){
                if(num != i){
                    count++;
                }
            }

            if(count == k){
                return i;
            }
        }
        return 0;
    }
}
