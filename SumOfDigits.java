import java.util.Scanner;
public class SumOfDigits {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" Welcome to the Sum of Digit Calculator");
        System.out.print(" Plz Enter the value :");
        int num = input.nextInt();

        int sum= sumDigit(num);
        System.out.println(" Sum of Digits is : " + sum);
    }
public static int sumDigit(int num){

      int sum=0;// accumalator  variable store value one by one ''
       
       while(num>0){
          
            sum += num % 10;
            num /= 10;
            
       }
      return sum;
   }
    
}

