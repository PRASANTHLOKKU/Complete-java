package Arrays;

public class Basic_Practice3 {
    public static void main(String[] args) {
        int[][] accounts = {
            {2,8,7},
            {7,1,3},
            {1,9,5}
        };

        System.out.println(maximumWealth(accounts));
    }

    static int maximumWealth(int[][] accounts){
        int max_sum = Integer.MIN_VALUE;
        // int maxRowIndex = 0;
        for(int i = 0; i < accounts.length; i++){
            int sum = 0;
            for(int j = 0; j < accounts[i].length; j++){
                sum = sum + accounts[i][j];
            }

            if(sum > max_sum){
                max_sum = sum;
                // maxRowIndex = i;
            }
        }
        return max_sum;
    }
}
