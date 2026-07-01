import java.util.Scanner;

public class RightShift {
    public static void main(String[] args) {
    

         Scanner input= new Scanner(System.in);
        System.out.println(" RIGHT  Shift Showcasing");
      System.out.println(" Enter your  number ");
        int num1= input.nextInt();
         

        int result = num1>>4 ;

         System.out.println("here is the result " + result );  
    }
}
