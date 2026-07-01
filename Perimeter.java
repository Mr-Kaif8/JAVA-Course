import java.util.Scanner;


public class Perimeter {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Value of A , B, C, D : ");
        int A = sc.nextInt();
         int B = sc.nextInt();
          int C = sc.nextInt();
           int D = sc.nextInt();

           int perim = A+B+C+D;
           System.out.println(" Your Result ARE : "  + perim);
    }
    
}
