import java.util.Scanner;
// gratest common divisor that means aisa numbe jo dono numbes ko katta ho ;
public class GCD {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println(" Welcome to the GCD calculator : ");
        System.out.println(":Enter your first and second number to find GCD :");
        int num1= sc.nextInt();
        int num2 = sc.nextInt ();
        int GCD = gcd(num1, num2);
        System.out.println("GCD of the numbers is : " + GCD);
    }
    public static int gcd( int num1 ,  int num2){
        int GCD=1;
        int i=2;
         int least = least(num1, num2);
        while(i<=least){
            if(num1 % i==0 && num2%i==0){
                 GCD = i;
            }
            i++;
        }
        return GCD;

    }
    public static int least(int num1,int num2){
        if (num1<num2){
            return num1;
        }else{
            return num2;
        }
        
    }

}
