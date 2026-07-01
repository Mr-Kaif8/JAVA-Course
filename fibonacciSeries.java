import java.util.Scanner;

public class fibonacciSeries {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Welcome to the fibonacci series :");
        System.out.println("Enter The Number up to which series has to be printed  :");
        int num = sc.nextInt();

        System.out.print(" here is your series :");
        fibonacci(num);

    }

    public static void fibonacci(int num) {

        if (num < 0)
            return;
        System.out.print("0");
        if (num == 0)
            return;
        System.out.print(" 1 ");

        int first = 0, second = 1;
        while (first + second <= num) {
            int third = first + second;
            System.out.print(third + " ");
            first = second;
            second = third;

        }

    }
}
// public class fibonacci{
//public static void main(String[ args]){

// Scanner input = new Scanner(System.in);
//     System.out.println("Enter number : ");
//     int n = input.nextInt();
//     int a = 0;
//     int b= 1;
//     System.out.print(a +" "+ b +" ");
//     for(int i=0;i<=n;i++){
//         int nextNum = a+b;
//         System.out.print(nextNum+" ");
//         a = b;
//         b = nextNum;
//}
//}