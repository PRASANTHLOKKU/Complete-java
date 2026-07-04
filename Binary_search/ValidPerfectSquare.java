package Binary_search;

public class ValidPerfectSquare {
    public static void main(String[] args) {
        int num = 17;

        boolean status = validateSquare(num);
        System.out.println(status);

    }

    static boolean validateSquare(int num){
        long start = 1;
        long end = num;

        while(start <= end){
            long mid = start +(end - start) / 2;
            long square = mid * mid;

            if(square == num){
                return true;
            }else if(square > mid){
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
        return false;
    }
}
