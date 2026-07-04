package Binary_search;

public class positionOfElement {
    public static void main(String[] args) {
        int[] arr = {2, 5, 7, 9, 12, 15, 18, 21, 25, 30, 35, 40, 45, 50};
        int target = 50;
        int ans = findPosition(arr, target);
        System.out.println(ans);

    }

    static int findPosition(int[] arr, int target){
        int start = 0;
        int end = 1;

        while(arr[end] < target){
            int newStart = end + 1;
            end = end + (end - start + 1) * 2;
            start = newStart;
        }
        return binarySearch(arr, target, start, end);
    }

    static int binarySearch(int[] arr, int target, int start, int end){
        while(start <= end){
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return mid;
            }

            if(arr[mid] < target){
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return -1;
    }
    
}
