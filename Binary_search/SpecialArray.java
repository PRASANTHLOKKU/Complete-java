package Binary_search;

public class SpecialArray {
    public static void main(String[] args) {
        int[] nums = {0, 4, 3, 0, 4};
        int result = findX(nums);
        System.out.println(result);
    }

    static int findX(int[] nums){
        for(int x = 0; x <= nums.length; x++){
            int count = 0;
            for(int num : nums){
                if(num >= x){
                    count++;
                }
            }

            if(count == x){
                return x;
            }
        }
        return -1;
    }
}
