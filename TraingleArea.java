import java.util.Scanner;

public class TraingleArea {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Enter the value of L And B :");

        int  length = input.nextInt();
        int bridth = input.nextInt();
         
        int Area = length*bridth/2;
        System.out.println(" your Area of Triangle " + Area);
    
}
}