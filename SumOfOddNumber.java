import java.util.Scanner;
public class SumOfOddNumber {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       System.out.println("Wlcome to sum of Odd no. Calculator");
       System.out.println("Plz Enter your number");
       int num = sc.nextInt();
        int sum = OddSum(num);
       System.out.println("Odd til :" + num + "is:" + sum );
    }
    public static int OddSum( int num){
        int sum = 0;
      int i=1;
      while(i <=   num){
        sum +=i; 
        i+=2;
      }
     return sum;
    }
}
