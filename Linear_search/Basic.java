package Linear_search;

public class Basic {
     public static void main(String[] args) {
        // Search_element(new int[]{5,9,5,665,78,68,895,84,97,9,84}, 9);

        // int[] num = {5,8,545,9,6,2,86,5,9,7,555,54};
        // int target = 554;

        // System.out.println(search_element(num, target)),;

        // System.out.println(search_char("PRASHANTH", 'H'));,

        // int[] num = {98,56,8,5,-8,-5,558,556,214,15,8};
        // int target = 8;
        // System.out.println(searchInRange(num, target, 1, 4));

        // int[] num = {};
        // System.out.println(min_num(num));

        int[][] num = {
            {5, 98, 5},
            {59, 87, 62},
            {6, 59, 87}
        };

        search2D(num);
    }

    // static void Search_element(int[] num, int target){
    //     if(num.length <= 1){
    //         System.out.println("You only have either one element or zero elements in the array.");
    //     }else{
    //         boolean status = false;
    //         for(int i = 0; i < num.length; i++){
    //             if(num[i] == target){
    //                 System.out.println("Element found at " + i + " index.");
    //                 status = true;
    //             }
    //         }

    //         if(!status){
    //             System.out.println("Element not found.");
    //         }
    //     }
    // }

    static int search_element(int[] num, int target){
        if(num.length == 0){
            return -1;
        }

        for(int i = 0; i < num.length; i++){
            if(num[i] == target){
                return i;
            }
        }
        return - 1;
    }

    static String search_char(String name, char a){

        if(name.length() == 0){
            return "Don't have a string";
        }

        for(int i = 0; i < name.length(); i++){
            if(a == name.charAt(i)){
                return "Found";
            }
        }

        return "Not found";
    }

    static String searchInRange(int[] num, int target, int start, int end){
        if(num.length == 0){
            return "No element found";
        }

        for(int i = start; i <= end; i++){
            if(num[i] == target){
                return "Element found";
            }
        }
        return "Element not found";
    }

    static int min_num(int[] num){
        if(num.length == 0){
            System.out.println("No element found");
            return -1;
        }

        int max = num[0];
        for(int i = 0; i < num.length; i++){
            if(num[i] < max){
                max = num[i];
            }
        }
        return max;
    }

    static void search2D(int[][] arr){
        int min = arr[0][0];

        for(int i = 0; i < arr.length; i++){
            for(int j = 0; j < arr[i].length; j++){
                if(arr[i][j] < min){
                    min = arr[i][j];
                }
            }
        }
        System.out.println(min);
    }
}
