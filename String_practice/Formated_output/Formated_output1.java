package String_practice.Formated_output;

// import java.util.Scanner;

public class Formated_output1 {
    public static void main(String[] args){

        /*int x = 10;
        double d = 1234.56789f;
        String s = "This is an example";

        System.out.printf("Hello %d %f %s world",x,d,s);*/

    /*Print with precision
    Print a number with:
    1 decimal
    2 decimals
    3 decimals */

    /*double a = 45.6789;
    System.out.printf("%.1f%n",a);
    System.out.printf("%.2f%n",a);
    System.out.printf("%.3f",a);*/

    /*Fixed width integer
    Print the number 100 in a width of 10
    Output should be right aligned*/

    /*int num = 100;
    System.out.printf("%-10d%n",num);
    System.out.printf("%10d",num);*/

    /*Left align string
    Print "Java" in width 10 (left aligned)*/

    /*String s = "Java";
    System.out.printf("%10s",s);*/

    /*Mix types
    Print:
    Name: Prasanth Age: 25 Score: 89.46*/

    /*String Name = "Prasanth";
    int Age = 25;
    double Score = 89.4618464f;

    /*System.out.printf("Name: %1s",Name);
    System.out.printf(" Age: %1d",Age);
    System.out.printf(" Score: %1.2f",Score);

    System.out.printf("Name: %s Age: %d Score: %.2f",Name,Age,Score);*/


    /*Student Report (Important)
    Print this properly aligned:
    Name       Age   Marks
    Ravi       22    78.56
    Anil       23    89.12
    Requirements:
    Columns aligned
    Marks → 2 decimal places*/

    /*System.out.printf("%-10s%-10s%-10s%n","Name","Age","Marks");
    System.out.printf("%-10s%-10d%-10.2f%n","Ravi",22,78.55525f);
    System.out.printf("%-10s%-10d%-10.2f","Anil",23,89.11879f);*/

    /*Product Price List
    Product     Price
    Laptop      75499.46
    Mouse       500.00
    Keyboard    1200.75
    Use:
    left alignment for product
    2 decimal precision for price*/

    /*System.out.printf("%-10s%-10s%n","Product","Price");
    System.out.printf("%-10s%-10.2f%n","Laptop",75499.4596f);
    System.out.printf("%-10s%-10.2f%n","Mouse",500.00000f);
    System.out.printf("%-10s%-10.2f","Keyboard",1200.746f);*/

    /*Number Table
    Print numbers from 1 to 5 like:
    Number   Square
    1        1
    2        4
    3        9
    4        16
    5        25
    Force alignment properly*/

    /*System.out.println("Enter a number: ");
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();
    System.out.printf("%-10s%-10s%n","Number","Square");

    for(int i=1; i <= num; i++){
        System.out.printf("%-10d%-10d%n",i,i*i);
    }*/

    /*Right aligned columns
           10
          100
         1000
        10000
    Same width for all*/

    /*System.out.printf("%5d\n",10);
    System.out.printf("%5d\n",100);
    System.out.printf("%5d\n",1000);
    System.out.printf("%5d",10000);*/

    /*Bill Receipt (Real-world scenario)
    Item        Qty    Price
    Apple       2      40.00
    Milk        1      25.50
    Bread       3      90.75
    -------------------------
    Total              156.25
    Requirements:
    Align everything properly
    Use precision
    Handle spacing cleanly*/

    /*System.out.printf("%-10s%-10s%-10s\n","Item","Qty","Price");
    System.out.printf("%-10s%-10d%-10.2f\n","Apple",2,40.00f);
    System.out.printf("%-10s%-10d%-10.2f\n","Milk",1,25.50f);
    System.out.printf("%-10s%-10d%-10.2f\n","Bread",3,90.75f);
    System.out.println("-------------------------");
    System.out.printf("%-19s%-10.2f","Total",156.25f);*/

    /*Multiplication Table (Formatted)
    Print table of 5:
    5 x 1 = 5
    5 x 2 = 10
    ...
    5 x 10 = 50
    Align numbers so output looks clean*/

    /*System.out.println("Enter table number: ");
    Scanner sc = new Scanner(System.in);
    int num = sc.nextInt();

    for(int i = 1; i <= 10; i++){
        System.out.printf("%-2d%-2s%-2d%-2s%-2d\n",num,"x",i,"=",(num*i));
    }

    sc.close();
    */

    
    }
}
