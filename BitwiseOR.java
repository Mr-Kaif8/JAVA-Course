import java.util.Scanner;

public class BitwiseOR {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Enter your first number and second number");
        int num1= input.nextInt();
        int num2 = input.nextInt();


         int result = num1 | num2;

         System.out.println("here is the result " + result );
    }
}
