import java.util.Scanner;

public class RelationalOperator {
    public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
          System.out.println("Welcome To The Driving License Portal");
            System.out.print(" Please Enter Your Age : ");
             int age = sc.nextInt();
             if(age>=18)
             {
                System.out.println("Your Are Eligible to Drive :");

             }
             else{
                System.out.println("  Ghar Ko Ja Bina Time Bitaye ");
             }


    }
    
}
