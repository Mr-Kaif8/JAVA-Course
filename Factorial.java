import java.util.Scanner;

public class Factorial {
    public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println("Welcome to Factorial Calculator ");
     System.out.println(" Plz enter your number");
     int num = sc.nextInt();
     
     long fact = FactorialNum(num);
     System.out.println(" here is your factorial of number :" + fact);
    }
    public static long FactorialNum(int num){
          
        if(num<2){
            return 1;
        }
            long fact= 1;
        int i = 2;
        while( i<=num){

             fact*=i;
            i++;
        }
        return fact;

    }
}
