package Methods;

public class basic4 {
    static double area(double l, double b){
        double Area = l * b;
        return Area;
    }

    static double area(double r){
        double Area = Math.PI * r * r;
        return Area;
    }

    static double area(double a, double b, double h){
        double Area = 0.5 * (a + b) * h;
        return Area;
    }

    static int reverse(int num){
        int temp = num;
        int count = 0;

        while(temp > 0){
            temp = temp / 10;
            count++;
        }

        int reverse = 0;

        for(int i = 0; i < count; i++){
            int digit = num % 10;
            reverse = reverse * 10 + digit;
            num = num / 10;
        }
        return reverse;
    }

    static void reverse_array(int[] a){
        System.out.print("Original array is: ");
        print_array(a);
        int[] b = new int[a.length];

        for(int i  = 0; i < a.length; i++){
            b[i] = a[a.length - 1 - i];
        }
        System.out.println();
        System.out.print("Reverse of the array is: ");
        print_array(b);
    }

    static void print_array(int[] a){
        System.out.println();

        System.out.print("{ ");
        for(int i = 0; i < a.length; i++){
            System.out.print(a[i]);
            if(i <= 9){
                System.out.print(", ");
            }
        }
        System.out.print(" }");
    }

    public static void main(String[] args){
        // System.out.println("Area of rectangle is: " + area(5, 5));
        // System.out.println("Area of a circle is: " + area(5.2745));
        // System.out.println("Area of trapezium is: " + area(12, 19, 18));

        // System.out.println(reverse(159));

        int[] a = {8,5,9,6,3,2,7,99,54,99,56};
        reverse_array(a);
    }
}
