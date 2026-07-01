import java.util.Scanner;


public class ArthOper {
public static void main(String[] args) {
    Scanner input = new Scanner(System.in);
    System.out.println(" Enter your first Number :");
    float num1= input.nextFloat();
    System.out.println("Enter the Second Number :");
    float num2 = input.nextFloat();


    float add= num1 + num2;
    float subtract = num1 -num2;
    float mul = num1* num2;
    float divi= num1/num2;
    float reminder= num1%num2;

    System.out.println("Your Results Are");
    System.out.println(" your Addition is : " +add);
    System.out.println(" your Subtraction is : " + subtract);
    System.out.println(" your Multiplication  is : " +mul);
    System.out.println(" your Division is : " +divi);
    System.out.println(" your Reminder is : " +reminder);
    

}
    


    
}
