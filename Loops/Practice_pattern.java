package Loops;

public class Practice_pattern {
    public static void main(String[] args){
        // square_pattern(4);
        // rectangle_pattern(4,7);
        // right_triangle(5);
        // inverted_right__triangle(5);
        // right_tri_num_pattern(5);
        // half_diamond_pattern(5);
        // square_number_pattern(5);
        // number_pattern(5);
        // number_pattern2(5);
        // opp_right_pattern(5);
        pyramid_pattern(5);
        

    }

    static void square_pattern(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void rectangle_pattern(int n,int m){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= m; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void right_triangle(int n){
        
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void inverted_right__triangle(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n + 1 ) - i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void right_tri_num_pattern(int n){
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
    
    static void half_diamond_pattern(int n){
        /* // First part
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }

        // Second part
        for(int k = 1; k < n; k++){
            for(int l = 1; l <= (n - k); l++){
                System.out.print("* ");
            }
            System.out.println();
        } */

        for(int i = 1; i <= (2 * n) - 1; i++){
            
            int star;
            if(i <= n){
                star = i;
            }else{
                star = (2 * n) - i;
            }

            for(int j = 1; j <= star; j++){
                System.out.print("* ");
            }
            System.out.println();
        } 
    }
    static void square_number_pattern(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                System.out.printf("%02d ",(i * j));
            }
            System.out.println();
        }
    }

    static void number_pattern(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= n; j++){
                System.out.printf("%02d ",(i + j) - 1);
            }
            System.out.println();
        }
    }

    static void number_pattern2(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 0; j <= i; j++){
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }

    static void opp_right_pattern(int n){
        // outer  loop
        for(int i = 1; i <= n; i++){
            // printing space
            for(int j = 1; j <= (n - i); j++){
                System.out.print("  ");
            }

            // printing *
            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void pyramid_pattern(int n){


        for(int i = 1; i <= n; i++){
            // printing spaces
            for(int j = 1; j <= (n - i);j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
}
