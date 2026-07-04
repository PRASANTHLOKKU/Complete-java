package Binary_search;

public class ceilOfSquareRoot {
    public static void main(String[] args) {
        int target = 0;
        int result = ceilRoot(target);
        System.out.println(result);
    }

    static int ceilRoot(int target){
        int start = 1;
        int end = target;
        int ans = -1;

        while(start <= end){
            int mid = start + (end - start) / 2;


            if((long)mid * mid >= target){
                ans = mid;
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }
        return ans;
    }
}
