import java.util.Scanner;
public class ArraySearching {
     public static void main(String[] args) {
        Scanner input =new Scanner(System.in);
        int[] arr ={ 1,34,45,32,55,65,75,3,53,98};
        System.out.println("Enter A number  you want to search : ");
        int num = input.nextInt();
        boolean isFound = isFound(arr, num);
        if(isFound){
            System.out.println("your number was found in the array : ");
        } else{
            System.out.println(" you're number is not found in the array : ");
        }

     }
     public static boolean isFound(int[] arr, int num){
          int i=0;
          while(i<arr.length){
            
            if(arr[i]==num){
                return true ;
            }
             
           
            i++;
          }

        return false;
     }
}
