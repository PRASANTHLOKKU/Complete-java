package Binary_search;

public class orderAgnostic{
    public static void main(String[] args){
        // int[] arr = {2, 4, 6, 8, 10, 12, 14, 16, 18, 20};
        int[] arr = {55, 52, 50, 49, 48, 45, 23, 20, 18, 14, 12, 5};
        int target = 5;

        int ans = searchOrder(arr, target);
        System.out.println(ans);

    }

    static int searchOrder(int[] arr, int target){
        int start = 0;
        int end = arr.length - 1;

        boolean check;

        if(arr[start] < arr[end]){
            check = true;
        }else{
            check = false;
        }

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target == arr[mid]){
                return mid;
            }
            
            if(check){
                if(target < arr[mid]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }else{
                if(target > arr[mid]){
                    end = mid - 1;
                }else{
                    start = mid + 1;
                }
            }
        }
        return - 1;
    }
}