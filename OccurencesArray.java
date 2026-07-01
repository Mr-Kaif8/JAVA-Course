import java.util.Scanner;

public class OccurencesArray {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter the No. of Element");
        int size = sc.nextInt();
        int [] numbers = new int[size ];
        System.out.println("Enter " +size+ "integers: ");
        int i = 0;
        while(i<size){
            numbers[i]=sc.nextInt();
 
            i++;
        }
      System.out.println("  You  Enterd :");
            i =0;
      while(  i<size ){
        System.out.println(  numbers [i] +" ");
        i++;
      }

    }
    public static void noOccurences(int )
    
}
