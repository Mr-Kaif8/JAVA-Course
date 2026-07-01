import java.util.Scanner;

public class BitewiseAND {
    public static void main(String[] args) {
     Scanner input = new Scanner(System.in); 
     System.out.println("welcome to the Bitwise AND opertaor working Area :");
     System.out.println("Now Enter the first number: ");
     int first = input.nextInt();
     System.out.println("Now Enter the Second  Number :");
     int second = input.nextInt();
     
     int  result = first & second ;
     System.out.println("The And result is " + result);



    }
}
