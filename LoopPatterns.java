import java.util.Scanner;
public class LoopPatterns {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println(" we are here to print ptterns :");
        System.out.println(" plz Enter the number of rows :");
        int rows = input.nextInt();
       RightHalfPyramid(rows);
        ReverseRightHalfPyramid(rows);
        LeftHalfPyramid(rows);

    }
     public static void LeftHalfPyramid( int Maxrows){
        System.out.println("this is your Left Half Pyramid :");
        int rows=Maxrows;
        while(rows>0){
            int j=0;
            // System.out.print(" *");
            while(j<rows){
                System.out.print("  ");
                j++; 
            } 
         int i =0;
         while(i<=(Maxrows-rows)){
            System.out.print(" *");
            i++;
         }
        System.out.println();
        rows--;
        }
    }
    public static void ReverseRightHalfPyramid(int maxrows){
        System.out.println("This is your ReverseRightHalfPyramid");
        int rows = maxrows;

        while(rows >0){
            System.out.print("*");
            int i=1;
            while(i< rows){
                System.out.print(" *");
                i++;
            }
            System.out.println();
            rows--;
        }
    }
    public static void RightHalfPyramid(int Maxrows) {
        System.out.println("This is your RightHalfPyramid");
         int rows = 0;
         
         while(rows<Maxrows ){
            System.out.print("*");
            int i=0;
            while(i<rows){
                System.out.print(" *");
                    i++;
 
            }
          
            System.out.println();
            rows++;
        }
    }
   
}
