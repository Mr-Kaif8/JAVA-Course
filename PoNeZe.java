import java.util.Scanner;

public class PoNeZe{
    public static void main (String[] args)
    {
        Scanner input = new Scanner(System.in);
        System.out.print(" Enter your number :");
        int num = input.nextInt();

         if(num>0){
            System.out.println(" Given Number Is Positive");
         }
         else if(num==0){
            System.out.println("THe Given Number is Zero:");
         }
         else {
            System.out.println("THe Number is Negative");
         }

    }
}