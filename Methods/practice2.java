package Methods;

public class practice2 {

    static boolean is_prime(int num){

        if(num <= 1){
            return false;
        }

        for(int i = 2; i <= Math.sqrt(num); i++){
            if(num % i == 0){
                return false;
            }
        }
        return true;
    }

    static int GCD(int m, int n){
        while(m != n){
            if(m > n){
                m = m - n;
            }else{
                n = n - m;
            }
        }
        return m;
    }
    static void maxElement(int a[]){
        int max = a[0];
        for(int i = 1; i < a.length; i++){
            if(max < a[i]){
                max = a[i];
            }
        }
        System.out.println(max);
    }
    
    public static void main(String[] args) {
        // is_prime(96);
        // System.out.println(is_prime(4));
        // GCD(35, 56);
        // System.out.println(GCD(25, 15));
        int[] a = {8,3,15,9,7};
        maxElement(a);
    }
    
}
