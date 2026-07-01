import java.util.Scanner;

public class Parameter {
    public static void main(String[] args) {
        //  Scanner sc = new Scanner(System.in);
     int num =SumTwoIntegers(4,7);
     int num2 =SumTwoIntegers(-4,87);
     int num3 =SumTwoIntegers(44,87);
      System.out.println(num);
       System.out.println(num2);
        System.out.println(num3);
      
    }
    public static int SumTwoIntegers(int first, int second){
       int sum = first + second ;

       System.out.println(" First Number  Received :" + first);
       System.out.println("Second Number Received : " + second );


       return sum;
    }
    
}
