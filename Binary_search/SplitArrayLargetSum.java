package Binary_search;

public class SplitArrayLargetSum {
    public static void main(String[] args) {
        // int[] nums = { 7, 2, 5, 10, 8 };
        int[] nums = {1, 2, 3, 4, 5};
        int k = 2;
        System.out.println(minimizedLargetSum(nums, k));

    }

    static int minimizedLargetSum(int[] nums, int k) {

        // Find the larget element in the array
        int start = nums[0];
        
        for(int i = 0; i <= nums.length - 1; i++){
            if(nums[i] > start){
                start = nums[i];
            }
        }

        // Finnd the sum of elements in the array
        int end = 0;
        for (int num : nums) {
            end = end + num;
        }
        
        while(start < end){
            int mid = start + (end - start) / 2;

            int pieces = 1;
            int sum = 0;
            
            for(int num : nums){
                if(sum + num > mid){
                    pieces++;
                    sum = num;
                }else{
                    sum = sum + num;
                }
            }

            if(pieces > k){
                start = mid + 1;
            }else{
                end = mid;
            }
        }
        return start;
    }
}
