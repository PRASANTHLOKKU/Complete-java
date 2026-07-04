package String_practice;

public class prac_string {
    public static void main(String args[]){
        // // String s1 = "Java";
        // // String s2 = "Java";

        // // System.out.println(s1 == s2);
        // // System.out.println(s1.equals(s2));

        // char[] ch = {'J','A','V','A',' ','P','r','o','G'};
        // String s = new String(ch,3,5);

        // // System.out.println(s);
        // // System.out.println(s.length());

        // System.out.println(s);

        // char c[] = {'a','b','c','d'};
        // String str = new String(c);
        // System.out.println(str);

        // byte b[] = {65,66,67,68,69,50};
        // String str = new String(b);
        // System.out.println(str);

        // String str = new String("Java");
        // System.out.println(str);

        // String str = "HELLO";
        // boolean s = "HELLO".equals(str);
        // System.out.println(s);
        // boolean s1 = "HELLO".contains(str);
        // System.out.println(s1);

    
        // byte str[] = {66,67,68,69};
        // String str2 = new String(str,2,2);
        // System.out.println(str2);

        // char c[] = {'H','E','L','L','O'};
        // String str = new String(c,2,3);
        // System.out.println(str);

        // String str = "JAVA PROGRAMMING";
        // System.out.println(str);

        // String str2 = "JAVA";
        // String str3 = new String("JAVA");
        // System.out.println(str2 == str3);
        // String str6 = "JAVA";
        // System.out.println(str2 == str6);

        // char c[] = {'H','E','L','L','O'};
        // String str4 = new String(c,2,2);
        // System.out.println(str4);

        // byte b[] = {65,66,67,68,69,70};
        // String str5 = new String(b);
        // System.out.println(str5);

        /*String str0 = "    Programming in JAVA     ";
        String str = "Programming";

        int l = str.length();
        System.out.println("Length of the string is: " + l);

        String str2 = str.toLowerCase();
        System.out.println("Lower case: " + str2);

        String str3 = str.toUpperCase();
        System.out.println("Upper case: " + str3);

        String str4 = str0.trim();
        System.out.println("Trim : " + str4);

        String str5 = str.substring(3);
        System.out.println("Substring form 1: " + str5);

        String str6 = str.substring(0, 3);
        System.out.println("Substring form 2: " + str6);

        String str7 = str.replace('m', 'n');
        System.out.println("Replacing a character in the word: " + str7);*/


        /*String str = "www.example.com";

        boolean check = str.startsWith("www");

        System.out.println(check);

        boolean end_check = ((str.endsWith("in")) | (str.endsWith("com")));
        System.out.println(end_check);*/

        // String str = "Mr. Prasanth lokku";

        /*System.out.println(str.startsWith("Mr."));
        System.out.println(str.startsWith("asa",6));

        System.out.println(str.endsWith("kku"));

        System.out.println(str.charAt(6));*/

        /*for(int i = 0; i < str.length(); i++){
            System.out.print(str.charAt(i));
        }*/

        // System.out.println(str.indexOf(".",5));

        // System.out.println(str.lastIndexOf("k"));

        // Find if the email id is on Gmail
        // Find username and domain name from email
        String email_id = "prasanth@gmail.com";
        boolean check = true;

        if(email_id.endsWith("@gmail.com")){
            System.out.println(check);
        }else{
            System.out.println(!check);
        }

        int i = email_id.indexOf("@");
        System.out.println(i);

        String user_name = email_id.substring(0, i);
        System.out.println("Username is: " + user_name);

        String domain_name = email_id.substring(i+1, email_id.length());
        System.out.println("Domain name is: " + domain_name);
        // System.out.println(email_id.endsWith("@gmail.com"));




    }
}
