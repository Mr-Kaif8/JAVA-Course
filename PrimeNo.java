import java.util.Scanner;

// Aisa no. jo khud ke alava kisi or se devide na hoo // 


public class PrimeNo {
    public static void main(String[] args) {     
        Scanner sc = new Scanner(System.in);
        System.out.println(" welcome to the prime No. Calculator ");
       System.out.println(":Enter your number to find Prime No. :");
        int num= sc.nextInt(); 
        boolean isPrime = isPrime( num);
    if(isPrime )
      {  System.out.println(" your no.is  prime  : ");
            }
            else{
                System.out.println(" your no. is not prime : " );
            }

        }

    public static boolean isPrime(int num) {
        int i=2 ;
        while(i < num){
            if(num % i ==0){
        
                return false ;
            } 
             i++;
            
        } 
        return true ;
    } 

}

