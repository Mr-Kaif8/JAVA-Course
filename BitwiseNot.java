import java.util.Scanner;
public class BitwiseNot{
    public static void main(String[] args) {
      
        Scanner input= new Scanner(System.in);
      System.out.println(" Enter your  number ");
        int num1= input.nextInt();
         


         int result = ~num1  ;

         System.out.println("here is the result " + result );  

         // answer is showing negative value after giving 11 value return -12 answer
         // bcz of it int is 4 bite that means he already pre 4 zeros in givind bit value add   and answer return in negative value 
    }
}

