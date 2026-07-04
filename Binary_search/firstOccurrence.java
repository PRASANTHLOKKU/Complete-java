package Binary_search;

import java.util.Arrays;

public class firstOccurrence {
    public static void main(String[] args) {
        int[] arr = {2, 4, 6, 8, 8, 8, 8, 8, 10, 12};
        int target = 8;
        System.out.println(Arrays.toString(occurrence(arr, target)));
    }

    static int[] occurrence(int[] arr, int target){

        int first = binarySearch(arr, target, true);
        int last = binarySearch(arr, target, false);

        return new int[]{first , last};
    }

    static int binarySearch(int[] arr, int target, boolean check){
        int start = 0;
        int end = arr.length - 1;
        int ans = -1;


        while(start <= end){
            int mid = start + (end -start) / 2;

            if(target < arr[mid]){
                end = mid - 1;
            }else if(target > arr[mid]){
                start = mid + 1;
            }else{
                ans = mid;

                if(check){
                    end = mid - 1;
                }else{
                    start = mid +1;
                }
            }
        }
        return ans;
    }
}
