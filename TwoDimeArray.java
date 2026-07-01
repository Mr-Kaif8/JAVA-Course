import java.util.Scanner;

public class TwoDimeArray{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
         
        System.out.println(" enter the size of rows :");
        int rows = input.nextInt();

        System.out.println("enter the size of columns :");
        int cols = input.nextInt();
          
         
         int [][]arr =new int [rows][cols];

         int i = 0;
         while(i<rows){
            int j=0;
            while(j<cols){
                System.out.print("Enter Element At ["+ i + "] ["+ j + "]: ");
                arr[i][j] = input.nextInt();
                j++;

            }
             i++;
         }
         System.out.println("Your 2D Array ");
         i=0;
         while((i<rows)){
            int j=0;
            while(j<cols){
                System.out.print(arr[i][j] +" ");
                j++;
                
            }
            System.out.println();
            i++;
         }
    }

}
