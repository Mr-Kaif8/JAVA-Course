import java.util.Scanner;

public class MultiTable {
 public static void main(String[] args) {
      Scanner input = new Scanner(System.in);
      System.out.println("welcome to multiplication world ");
      System.out.println(" enter the number");
      int num = input.nextInt();
      MultiplicationTable(num);
 }
 public static void MultiplicationTable(int num )
 {
    int i=1;
    while(i<=10)
        {
            System.out.println(num+ "X"+ i +"=" + num*i);
            i++;
        }

 }
}                      