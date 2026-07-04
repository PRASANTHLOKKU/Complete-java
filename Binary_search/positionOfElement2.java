package Binary_search;

import java.util.Arrays;

public class positionOfElement2 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 6, 6, 6, 6, 6, 8, 10};
        int target = 6;

        System.out.println(Arrays.toString(searchRange(arr, target)));
    }

    static int[] searchRange(int[] arr, int target){
        int start = binarySearch(arr, target, true);
        int end = binarySearch(arr, target, false);
        return new int[] {start, end};
    }

    static int binarySearch(int[] arr, int target, boolean check){
        int start = 0;
        int end = arr.length - 1;
        int ans = -1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target < arr[mid]){
                end = mid - 1;
            }else if(target > arr[mid]){
                start = mid + 1;
            }else{
                ans = mid;
                if(check){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
