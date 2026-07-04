package Practice;

// public class practice2 {
//     int id;
//     String name;
    
//     void display(){
//         System.out.println("ID number is: " + id + " \n" + "Name of the employee is: " + name);
//     }

//     public static void main(String args[]){
//         practice2 pra = new practice2();

//         pra.id = 34;
//         pra.name = "prasanth";
//         pra.display();
//     }
// }
class Demo{
    void Music_player(){
        System.out.println("Playing music.......");
    }

    String Get_me_a_pen(int cost){
        
        if(cost <10){
            return "I don't have a pen less than 10 rs";
        }else{
            return "I have a pen";
        }
    }
}

class maths{
    int square(int n){
        return n*n;
    }
}
class prac{
    void show(){
        System.out.println("no input");
    }

    void shows(int x){
        System.out.println("Value of x is: " + x);
    }
}

class St_method{
    static void teach(){
        System.out.println("This is a static method");
    }
}

public class practice2{
    public static void main(String args[]){

        // Demo Dm = new Demo();
        // Dm.Music_player();
        // String res = Dm.Get_me_a_pen(15);
        // System.out.println(res);

        // maths mts = new maths();
        // int res1 = mts.square(5);
        // System.out.println(res1);


        // prac obj = new prac();

        // obj.show();
        // obj.shows(20);

        // St_method.teach();

    }
}