import java.util.Scanner;
public class GreatestOfThree {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter your Three numbers ");
        int n1 =sc.nextInt();
         int n2 =sc.nextInt();
          int n3 =sc.nextInt();

          if(n1>=n2 && n1>=n3){
            System.out.println(n1 + " IS the Greatest number");
          }
          else if(n2>=n3 && n2>=n1){
            System.out.println(n2 + " Is The Greatest Number :");
          }
          else{
            System.out.println(n3 + " Is The Gratest Number ");
          }
        
    }
}
