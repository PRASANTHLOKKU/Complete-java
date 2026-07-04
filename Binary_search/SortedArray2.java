package Binary_search;

public class SortedArray2 {
    public static void main(String[] args) {
        int[] arr = {4, 5, 6, 6, 7, 0, 1, 2, 4, 4};;
        int target = 3;
        boolean result = searchSortedArray(arr, target);
        System.out.println(result);
    }

    static boolean searchSortedArray(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return true;
            }

            if(arr[start] == arr[mid] && arr[mid] == arr[end]){
                start++;
                end--;
            }else if(arr[start] <= arr[mid]){
                if(target >= arr[start] && target < arr[mid]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }else{
                if(target > arr[mid] && target <= arr[end]){
                    start = mid + 1;
                }else{
                    end = mid - 1;
                }
            }
        }
        return false;
    }
}
