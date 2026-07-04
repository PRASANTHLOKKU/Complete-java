package Loops;

public class Triangle_patterns {
    public static void main(String[] args){

        // left_aligned_pattern(5);
        // left_aligned_pattern2(5);
        // right_aligned_pattern(5);
        // right_aligned_pattern2(5);
        // center_increasing(5);
        // centered_solid_pattern(5);
        // inverted_pyramid_pattern(5);
        // diamond_pattern(5);
        // half_diamond_pattern(5);
        // number_pattern(5);
        // number_pattern2(5);
        // hollow_pattern(5);
        // diamond_pattern2(5);
        // left_inv_triangle(5);
        // hallow_triangle(5);
        // hollow_square(5);
        hollow_pyramid(5);
    }

    static void left_aligned_pattern(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void left_aligned_pattern2(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n + 1 ) - i; j++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void right_aligned_pattern(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n - i); j++){
                System.out.print("  ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void right_aligned_pattern2(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (i - 1); j++){
                System.out.print("  ");
            }

            for(int k = 1; k <= (n + 1) - i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void center_increasing(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n - i); j++){
                System.out.print(" ");
            }

            for(int k = 1; k <= i; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void centered_solid_pattern(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n - i); j++){
                System.out.print("  ");
            }

            for(int k = 1; k <= (2 * i) - 1; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void inverted_pyramid_pattern(int n){

        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (i - 1); j++){
                System.out.print("  ");
            }

            for(int k = 1; k <= (2 * (n - i) + 1); k++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void diamond_pattern(int n){

        // Upper half
        for(int i = 1; i <= n; i++){
            for(int j = 1; j <= (n - i); j++){
                System.out.print("  ");
            }

            for(int k = 1; k <= (2 * i) - 1; k++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
        // Lower half
        for(int l = 1; l < n; l++){
            for(int m = 1; m <= l; m++){
                System.out.print("  ");
            }
            
            for(int o = 1; o <= 2 * (n - l) - 1; o++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void half_diamond_pattern(int n){

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= row; col++){
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower half
        for(int row = 1; row < n; row++){
            for(int col = 1; col <= (n - row); col++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void number_pattern(int n){
        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= row; col++){
                System.out.print(col + " ");
            }
            System.out.println();
        }
    }

    static void number_pattern2(int n){
        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= row; col++){
                System.out.print(row + " ");
            }
            System.out.println();
        }
    }

    static void hollow_pattern(int n){
        // for(int row = 1; row <= n; row++){
        //     for(int col = 1; col <= row; col++){

        //         if((row == 3 && col == 2) || (row == 4 && col == 2) || (row == 4 && col == 3)){
        //             System.out.print("  ");
        //         }else{
        //             System.out.print("* ");
        //         }
        //     }
        //     System.out.println();
        // }

        for(int row = 1; row <= n; row++){
            for(int space = 1; space <= (n - row); space++){
                System.out.print(" ");
            }
            for(int col = 1; col <= row; col++){
                if((row == 5) || (col == 1) || (row == col)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void diamond_pattern2(int n){

        // upper part
        for(int row = 1;  row <= n; row++){
            for(int space = 1; space <= (n - row); space++){
                System.out.print("  ");
            }

            for(int star = 1; star <= (2 * row) - 1; star++){
                System.out.print("* ");
            }
            System.out.println();
        }

        // lower part
        for(int lower_row = 1; lower_row < n; lower_row++){
            for(int lower_space = 1; lower_space <= lower_row; lower_space++){
                System.out.print("  ");
            }

            for(int lower_star = 1; lower_star <= 2*(n - lower_row) - 1;lower_star++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void left_inv_triangle(int n){

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= (row - 1); col++){
                System.out.print("  "); 

            }

            for(int star = 1; star <= (n - row) + 1; star++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }

    static void hallow_triangle(int n){

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= n; col++){
                
                if((row == 1) || (col == 5) || (row == col)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void hollow_square(int n){

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= n; col++){
                if((row == 1) || (col == 1) || (row == 5) || (col == 5)){
                    System.out.print("* ");
                }else{
                    System.out.print("  ");
                }
            }
            System.out.println();
        }
    }

    static void hollow_pyramid(int n){

        for(int row = 1; row <= n; row++){
            for(int col = 1; col <= (n - row); col++){
                System.out.print(" ");
            }

            for(int star = 1; star <= row; star++){
                System.out.print("* ");
            }
            System.out.println();
        }
        
    }

}
