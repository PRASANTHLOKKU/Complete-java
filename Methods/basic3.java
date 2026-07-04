package Methods;

public class basic3 {
    void change(int x){
        x = 50;
        System.out.println("value of x is: " + x);
    }

    static int add(int a, int b){
        return a + b;
    }
    static double add(double a, double b){
        return a + b;
    }
    static int add(int a, int b, int c){
        return a * (b + c);
    }

    public static void main(String[] args) {
        // int a = 10;

        // basic3 b = new basic3();
        // b.change(a);
        // System.out.println(a);

        System.out.println(add(255, 145));
        System.out.println(add(25.5, 2.56));
        System.out.println(add(25, 5, 15));
    }
}
