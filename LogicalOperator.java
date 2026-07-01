import java.util.Scanner;

public class LogicalOperator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to Ticket Discount Calculator :");
        System.out.print(" Enter your Age :");
        int age = sc.nextInt();
        System.out.println("Are you female ? (true/false)");
        Boolean isFemale = sc.nextBoolean();

           if(age<5){
            System.out.println(" you Got 75% Discount :");
           }
           else if( isFemale){
            System.out.println("You Got 50% Discount :");
           }
           else if(age>60 && !isFemale){
            System.out.println("You Got 25% Discount :");
            
           }
           else{
            System.out.println("You Got No Discount");
           }
    }
}
