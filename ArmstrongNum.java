import java.util.Scanner;

public class ArmstrongNum {
    public static void main(String[] args) {
     Scanner sc= new Scanner(System.in);
     System.out.println(" Welcome to Armstrong Number :");
     System.out.println(" Plz enter the Number : ");
     int num = sc.nextInt();
     boolean isArmstrong = isArmstrong(num);
    //  System.out.println(isArmstrong); // for debugging the code ; 
      if(isArmstrong){
        System.out.println("You're number is Armstrong : ");
      }
      else{
        System.out.println(" you're number is not Armstrong : ");
      }

     
    }
    public static boolean isArmstrong(int num){
    int noofDigit = noofDigit(num);

      int copyNum =num ;
    // System.out.println("No of Digit " +  noofDigit); // for debugging the code only the purose  

     int finalnumber = 0;
   while(copyNum>0){ //there is the problem bcz it take num as a copy variable sowe change the name as copynum and pass the num uper ki side hum ek  new variable create karenge 
    int digit = copyNum % 10 ;
    copyNum /=10;
     finalnumber += pow(digit , noofDigit) ;
 
   }
          return finalnumber == copyNum;    
    }
    public static int pow(int num1 , int num2){
        int result = 1;
        int i= 0;
        while(i<num2){
            result *= num1;
            i++;
          
        }
        //  System.out.println("the  power of " + num1   + " is " + result);// use only for this line to debuge the code through sout meThod to find the problems 

         return result; 
        
    }
    public static int noofDigit(int num){ 
        int digit = 0;
        while(num>0){
            num /=10;
            digit++;
        }
        return digit;
    }
}
