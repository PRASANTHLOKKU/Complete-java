package Methods;

public class basic2 {
    static void change(int[] A, int index, int value){
        A[index] = value;

    }
    public static void main(String[] args) {
        int[] A = {6,9,9,54,6,5,52};
        change(A, 0, 8);

        for(int x : A){
            System.out.print( x + " ");
        }
    } 
}
