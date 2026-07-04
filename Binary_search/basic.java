package Binary_search;

public class basic {
    public static void main(String[] args) {
        // For sorted array (Ascending order)
        // int[] arr = { -18, -12, -4, 0, 2, 3, 4, 15, 16, 18, 22, 45, 89 };
        // int target = 8;
        // int result = BinarySearch(arr, target);
        // System.out.println("Target vale is at index: " + result);

        // for sorted array (Descending order)
        // int[] arr = { 89, 45, 22, 18, 16, 15, 4, 3, 2, 0, -4, -12, -18 };
        // int target = 0;
        // int result = BinarySearch2(arr, target);
        // System.out.println(result);

        // Find out whether the given array is in ascending or descending order
        // int[] arr = { 89, 45, 22, 18, 16, 15, 4, 3, 2, 0, -4, -12, -18 };
        // int target = 15;
        // int result = searchSort(arr, target);
        // System.out.println(result);

        // int[] numbers = {2, 3, 5, 9, 14, 16, 18};
        // int target = 2;

        // int result = basicBinarySearch(numbers, target);
        // System.out.println(result);

        // Find the ceiling number
        // int[] arr = {2, 3, 5, 9, 14, 16, 18};
        // int target = 15;
        // int result = ceilingArray(arr, target);
        // System.out.println(result);

        // Find the floor of a number
        // int[] arr = {2, 3, 5, 9, 14, 16, 18};
        // int target = 15;
        // int result = floorOfANumber(arr, target);
        // System.out.println(result);

        // Find the smallest letter greater than the target
        char[] letters = {'c', 'f' ,'j'};
        char target = 'j';
        char result = nextGreatestLetter(letters, target);
        System.out.println(result);

    }

    static int BinarySearch2(int[] arr, int target){

        int start = 0;
        int end = arr.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target > arr[mid]){
                end = mid - 1;
            }else if(target < arr[mid]){
                start = mid + 1;
            }else{
                return mid;
            }
        }
        return -1;
    }

    static int BinarySearch(int[] arr, int target) {

        int start = 0;
        int end = arr.length - 1;

        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (target < arr[mid]) {
                end = mid - 1;
            } else if (target > arr[mid]) {
                start = mid + 1;
            } else {
                return mid;
            }
        }
        return -1;
    }

    static int searchSort(int[] arr, int target){

        int start = 0;
        int end = arr.length - 1;

        boolean status;

        if(arr[start] < arr[end]){
            status = true;
        }else{
            status = false;
        }

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target == arr[mid]){
                return mid;
            }

            if(status){
                if(target > arr[mid]){
                    start = mid + 1;
                }else if(target < arr[mid]){
                    end = mid - 1;
                }
            }else{
                if(target > arr[mid]){
                    end = mid - 1;
                }else if(target < arr[mid]){
                    start = mid + 1;
                }
            }
        }
        return -1;
    }

    static int basicBinarySearch(int[] numbers, int target){

        int start = 0;
        int end = numbers.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target > numbers[mid]){
                start = mid + 1;
            }else if(target < numbers[mid]){
                end = mid - 1;
            }else{
                return mid;
            }
        }
        return -1;
    }

    static int ceilingArray(int[] arr, int target){

        int start = 0;
        int end = arr.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target > arr[mid]){
                start = mid + 1;
            }else if(target < arr[mid]){
                end = mid - 1;
            }else{
                return mid;
            }
        }
        
        return arr[start];
    }

    static int floorOfANumber(int[] arr, int target){
        int start = 0; 
        int end = arr.length - 1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target > arr[mid]){
                start = mid + 1;
            }else if(target < arr[mid]){
                end = mid - 1;
            }else{
                return arr[mid];
            }
        }
        return arr[end];
    }

    static char nextGreatestLetter(char[] letters, char target) {
        int start = 0; 
        int end = letters.length -1;

        while(start <= end){
            int mid = start + (end - start) / 2;

            if(target < letters[mid]){
                end = mid - 1;
            }else{
                start = mid + 1;
            }
        }

        return letters[start % letters.length];
    }
}
