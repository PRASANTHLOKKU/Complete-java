package Methods;

class students2 {
    private int marks;
    public void set_marks(int m){
        if(m > 0){
            marks = m;
        }
    }
    public void display(){
            System.out.println(marks);
    }

    public static void main(String[] args) {
        // students2 s = new students2();
        // s.set_marks(-500);
        // s.display();

    }
}

