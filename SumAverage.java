import java.util.Scanner;
public class SumAverage {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print(" Plz Enter the Size of Element :");
        int size = input.nextInt();
        int[] nums = new int[size];
        int i = 0;
        while(i<size){
            System.out.print(" enter element no " +( i+1 )+ ": ");
            nums[i]=input.nextInt();
            i++;
        }

        double avg = avg(nums);
        System.out.print("the Average is : " + avg);
        long sum = sum(nums);
        System.out.print(" the sum of  array is : " + sum);
    }
    public static long sum(int[] nums){
        int i=0;
         long sum = 0;
        while(i<nums.length){
            
            sum += nums[i];

            i++;
        }
                 return sum;
    }    
       public static double avg(int[] nums){
           int i=0;
           double sum = 0;
           while(i<nums.length){
            sum += nums[i];
             
           }
           return (sum /= nums.length);
    } 
}
