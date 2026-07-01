 import java.util.Scanner;

public class  palindromeN {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to the  palindrome number : ");
         System.out.println(" please enter the number : " );
        int num = sc.nextInt();
         boolean Ispalindrome = Ispalindrome(num);
         if( Ispalindrome){
            System.out.println(" number is palindrome :");
         }else{
            System.out.println(" number is not palindrome :");
         }


        
    }
       public static boolean Ispalindrome(int num){
       int reverse = reverse(num);
       return num== reverse;
       }
    public static int reverse(int num){
        int newNum = 0;
         while(num>0){
            int digit =  num %  10 ;
            newNum = newNum * 10 + digit;
            num /= 10;
         }


        return newNum;
    }
}
