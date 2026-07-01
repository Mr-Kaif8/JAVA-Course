import java.util.Scanner;
public class EvenOrOdd {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
         System.out.println("welcome t odd/even calculator");
         System.out.println(" enter your Number :");
         int num = sc.nextInt();


         if((num & 1)==1){
            System.out.println(" Your number is odd : " + num);
         }
         else{
            System.out.println("Your number is Even :" + num);
         }
        

    }
}
 