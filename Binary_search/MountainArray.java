package Binary_search;

public class MountainArray {
    public static void main(String[] args) {
        int[] arr = { 1, 2, 3, 4, 5, 3, 1 };
        int result = peakIndex(arr);
        System.out.println(arr[result]);

    }

    static int peakIndex(int[] arr){
        int start = 0;
        int end = arr.length - 1;

        while(start < end){
            int mid = start + (end - start) / 2;

            if(arr[mid] > arr[mid + 1]){
                end = mid;
            }else{
                start = mid + 1;
            }
        }
        return start;
    }

}

    // static int binarySearch(int[] arr, int target){
    //     int start = 0;
    //     int end = arr.length - 1;

    //     while(start <= end){
    //         int mid = start + (end - start) / 2;

    //         if(target > arr[mid]){
    //            start = mid + 1;
    //         }else{
    //             end = mid - 1;
    //         }
    //     }
    // }

