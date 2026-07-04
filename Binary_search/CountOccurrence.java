package Binary_search;

public class CountOccurrence {
    public static void main(String[] args){
        int[] arr = {0, 2, 4, 6, 8, 8, 8, 8, 8, 10};
        int target = 8;
        int result = count_occurrence(arr, target);
        System.out.println(result);
    }

    static int count_occurrence(int[] arr, int target){
        int start = binarySearch(arr, target, true);

        if(start == -1){
            return 0;
        }
        int last = binarySearch(arr, target, false);

        return last - start + 1;
    }

    static int binarySearch(int[] arr, int target, boolean status){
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
                if(status){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
        }
        return ans;
    }
}
