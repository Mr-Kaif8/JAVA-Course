import java.util.Scanner;

public class SimpleInterest {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Enter the value P ,R , T");
        
        float P = input.nextFloat();
        float R = input.nextFloat();
        float T = input.nextFloat();

        float SimpleIntest= (P*R*T)/100;

        System.out.println(" Value of Simple Interest " + SimpleIntest);

    }
    
}
