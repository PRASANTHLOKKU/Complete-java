package Practice;

// import java.util.List;
import java.util.Scanner;

public class switch_case {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a operator: ");
        char ch = sc.next().trim().charAt(0);

        if (ch == '+' || ch == '-' || ch == '*' || ch == '/' || ch == '%') {

        System.out.println("Enter a number: ");
        int number_1 = sc.nextInt();

        System.out.println("Enter another number: ");
        int number_2 = sc.nextInt();

        int answer = 0;

        switch (ch) {
        case '+':
        answer = number_1 + number_2;
        break;

        case '-':
        answer = number_1 - number_2;
        break;

        case '*':
        answer = number_1 * number_2;
        break;

        case '/':
        if (number_2 != 0) {
        answer = number_1 + number_2;
        } else {
        System.out.println("Invalid credits!!!!.....");
        }
        break;
        case '%':
        answer = number_1 % number_2;
        break;

        default:
        System.out.println("Entered invalid operator....!!!!!");

        }
        System.out.println("Using " + ch + " the answer of two numbers is: " +
        answer);

        }else{
        System.out.println("Entered invalid operator....!!!!!");
        }

        sc.close();

        // Scanner sc = new Scanner(System.in);

        // String fruit = sc.next();

        // switch(fruit){
        // case "MANGO" -> System.out.println("King of fruits");
        // case "Apple" -> System.out.println("A sweet red fruit");
        // case "Orange" -> System.out.println("Round fruit");
        // default -> System.out.println("Please enter a valid fruit");
        // }
        // sc.close();

        // Department and sub/labs

        
        // sc.close();
    }
}