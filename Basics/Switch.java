package Basics;

import java.util.Scanner;

public class Switch {
    public static void main(String args[]){
        
        // Scanner sc = new Scanner(System.in);
        // System.out.println("Enter a day: ");
        // String day =sc.nextLine();

        // switch (day){
        //     case "saturday","sunday" -> System.out.println("Today is holiday");

        //     case "monday" -> System.out.println("You have morning shift");
        
        //     case "tuesday" -> System.out.println("you have afternoon shift");
                
        //     case "wednesday","thursday" -> System.out.println("you have night shift");
              
        //     case "friday" -> System.out.println("you have two shifts today");

        //     default -> System.out.println("you entered the wrong day");
        // }
        // sc.close();

        // --------------------------------------------------------------------------------------------

        // method 2


        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a day: ");
        // String day = sc.next();

        // switch(day){
        //     case "monday","wednesday" -> System.out.println("You have morning shift");
        //     case "tuesday","thursday" -> System.out.println("You have afternoon shift");
        //     case "friday" -> System.out.println("You have night shift");
        //     default -> System.out.println("Today is a hoiday");
        // }
        // sc.close();


        // ---------------------------------------------------------------------------------------------

        // method 3

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a day: ");
        // String day = sc.next();
        // String result = "";
        
        // switch(day){
        //     case "monday","tuesday" -> result = "Today you have morning shift";

        //     case "Wednesday", "thursday" -> result = "Today you have afternoon shift";

        //     case "friday" -> result = "Today you have night shift";

        //     default -> result = "Today is a holiday";
        // }
        // System.out.println(result);
        // sc.close();
    
        // ------------------------------------------------------------------------------------

        // method 4

        // Scanner sc = new Scanner(System.in);
        // System.out.print("Enter a day: ");
        // String day = sc.next();
        // String result = "";

        // result = switch(day){
        //     case "monday","tuesday" -> "Today you have morning shift";
        //     case "wednesday", "thursday" -> "Today you have afternoon shift";
        //     case "firday" -> "Today you have night shift";

        //     default -> "Today is a holiday";
        // };
        // System.out.println(result);
        // sc.close();

        // -----------------------------------------------------------------------------------------

        // method 5

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a day: ");
        String day = sc.next();
        String result = "";

        result = switch(day){
            case "monday","tuesday": yield "Today you have morning shift";

            case "wednesday","thursday": yield "Today you have afternoon shift";

            case "friday": yield "Today you have night shift";

            default: yield "Today is holiday";
        };
        System.out.println(result);
        sc.close();
    }
}
