package Loops;

// import java.util.Scanner;

public class Basic_practice {
    // Positive or Negative number

    public static void main(String[] args) {
        // System.out.println("Enter a nnumber: ");
        // Scanner sc = new Scanner(System.in);

        // int num = sc.nextInt();

        // if(num < 0){
        // System.out.println("Enter a positive number");
        // }else if(num == 0){
        // System.out.println("Enter a number greater than zero");
        // }else{

        // }
        // sc.close();

        // Leap year

        /*
         * System.out.println("Enter a year: ");
         * Scanner sc = new Scanner(System.in);
         * int year = sc.nextInt();
         */

        // if((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0)){
        // System.out.println("Leap year");
        // }else{
        // System.out.println("Not a leap year");
        // }

        /*
         * if(year % 4 == 0){
         * if(year % 100 == 0){
         * if(year % 400 == 0){
         * System.out.println("Leap year");
         * }else{
         * System.out.println("Not a leap year");
         * }
         * }else{
         * System.out.println("Leap year");
         * }
         * }else{
         * System.out.println("Not a leap year");
         * }
         */

        // Find type of website and protocol used

        /*
         * String url = "https://www.google.com";
         * 
         * int l = url.indexOf(":");
         * // System.out.println(l);
         * 
         * String pro_type = url.substring(0, l);
         * // System.out.println(web_type);
         * 
         * System.out.print("Protocol type is: ");
         * if(pro_type.equalsIgnoreCase("https")){
         * System.out.print("Hyper text transfer protocol secure");
         * }else if(pro_type.equalsIgnoreCase("http")){
         * System.out.print("Hyper text transferr protocol");
         * }else if(pro_type.equalsIgnoreCase("ftp")){
         * System.out.print("File transfer protocol");
         * }else{
         * System.out.print("Type not mentioned");
         * }
         * 
         * System.out.println();
         * int m = url.lastIndexOf(".");
         * // System.out.println(m);
         * 
         * String web_type = url.substring(m+1, url.length());
         * // System.out.println(web_type);
         * 
         * System.out.print("Website type is: ");
         * if(web_type.equalsIgnoreCase("com")){
         * System.out.print("Commercial");
         * }else if(web_type.equalsIgnoreCase("org")){
         * System.out.print("Organization");
         * }else if(web_type.equalsIgnoreCase("net")){
         * System.out.print("Network");
         * }else{
         * System.out.print("Web type is not mentioned");
         * }
         */

        // Display name of the day based on number

        /*
         * System.out.println("Enter day number: ");
         * Scanner sc = new Scanner(System.in);
         * int day_number = sc.nextInt();
         * 
         * switch (day_number) {
         * case 1:
         * System.out.println("MONDAY");
         * break;
         * case 2:
         * System.out.println("TUESDAY");
         * break;
         * case 3:
         * System.out.println("WEDNESDAY");
         * break;
         * case 4:
         * System.out.println("THURSDAY");
         * break;
         * case 5:
         * System.out.println("FRIDAY");
         * break;
         * case 6:
         * System.out.println("SATURDAY");
         * break;
         * case 7:
         * System.out.println("SUNDAY");
         * break;
         * default:
         * System.out.println("You have a value out of range");
         * break;
         * }
         * sc.close();
         */

        // Make a menu driver program for arithmetic operations

        /*System.out.println("Menu:");
        System.out.println("1. ADD");
        System.out.println("2. SUB");
        System.out.println("3. MUL");
        System.out.println("4. DIV");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the operation you want to perform: ");
        String text = sc.next();
        text = text.toUpperCase();

        System.out.println("Enter two numbers: ");
        int num = sc.nextInt();
        int num2 = sc.nextInt();

        switch (text) {
            case "ADD":
                System.out.println("Addition of two numbers is: " + (num + num2));
                break;
            case "SUB":
                System.out.println("Subtraction of two numbers is: " + (num - num2));
                break;
            case "MUL":
                System.out.println("Multiplication of two numbers is: " + (num * num2));
                break;
            case "DIV":
                if (num2 == 0) {
                    System.out.println("Undefined");
                } else if (num == 0) {
                    System.out.println("Division of 0 by any number is 0.");
                } else {
                    System.out.println("Division of two number is: " + (num / num2));
                }
                break;
            default:
                System.out.println("Entered the wrong menu option");
                break;
        }

        sc.close();*/

        /*int i=0;
        for(;i <= 10;){
            System.out.println(i);
            i++;
        }*/
    }
}
