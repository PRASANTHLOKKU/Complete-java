package Binary_search;

public class floorOfaNumber {
    public static void main(String[] args) {
        int[] arr = { 2, 4, 6, 8, 10 };
        int target = 5;
        int result = binarySearch(arr, target);
        System.out.println(result);
    }

    static int binarySearch(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;
        int ans = -1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(arr[mid] == target){
                return arr[mid];
            }

            if(arr[mid] < target){
                ans = arr[mid];
                start = mid + 1;
            }else{
                end = mid - 1;
            }
        }
        return ans;

        // while(start <= end){
        //     int mid = start + (end - start) / 2;

        //     if(arr[mid] < target){
        //         ans = arr[mid];
        //         start = mid + 1;
        //     }else if(arr[mid] > target){
        //         end = mid - 1;
        //     }else{
        //         ans = arr[mid];
        //         start = mid + 1;
        //     }
        // }
        // return ans;
    }
}
