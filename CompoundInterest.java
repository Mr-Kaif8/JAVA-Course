import java.util.Scanner;

public class CompoundInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         System.out.println("Enter the value P ,R , T");
        
        float P = input.nextFloat();
        float R = input.nextFloat();
        float T = input.nextFloat(); 

        double compInterest= P*Math.pow((1+ R/100),T);
        System.out.println(" Here is your Compound Interest " + compInterest);
    }
    
}
