import java.util.Scanner;

public class LCM {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("welcome to the LCM calculator : ");
        System.out.println("Plz Enter the 1st Number to Find the LCM :");
        int num = sc.nextInt();
         System.out.println("Plz Enter the 2nd Number to Find the LCM :");
        int num2 = sc.nextInt();

         int LCM = LCMCalculate(num, num2);
         System.out.println("the LCM of this number is : " + LCM);
    }
    public static int LCMCalculate( int num , int num2){
         int i=1;
         while( true){ // that not mean ye infinite loop  mein phasega   
            int factor = num*i;
        if(factor % num2 ==0){ // ye wali condition kabhi to sahi hogi ye tabhi bahar aayega ;

           return factor; // functio exit from the return statement and it will never engage in infinite loop;  

        }
        i++;
         }
    }
}
