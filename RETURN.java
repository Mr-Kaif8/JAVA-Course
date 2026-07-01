import java.util.Scanner;
public class RETURN {
       public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        greet();
        System.out.print(" Enter two numbers");
        int num1 = input.nextInt();
        int num2 = input.nextInt();

          int result = num1 + num2;
          System.out.println(" the sum of your number : " + result);
        // return( result);
    }
    public static void greet() {
        System.out.println("Welcome to the calculator : ");
        
    }
}
