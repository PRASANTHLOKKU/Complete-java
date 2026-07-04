package Methods;

public class practice {
    public static void main(String[] args){
        // int a = 10, b = 15;
        // practice pra = new practice();
        // System.out.println(pra.max(a, b));
        String email = "prasanthlokku@gmail.com";
        int index = email.indexOf('@');
        String name = email.substring(0, index);
        System.out.println(name);
    }
    int max(int x, int y){
        if(x > y){
            return x;
        }else{
            return y;
        }
    }
}
