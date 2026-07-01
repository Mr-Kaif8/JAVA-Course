import java.util.Scanner;
public class GradeSystem {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("here is your Grade calculator");
        System.out.println("ENTER YOUR number :");
        int num=input.nextInt();
        if (num>=90){
            System.out.println("Your Grade is A :");
        }
        else if(num>=75){
            System.out.println("Your Grade is B :");
        }
        else if(num>60){
            System.out.println("Your Grade is C :");
        }
        else if(num>50){
            System.out.println("Your Grade is D : ");
        }
        else{
            System.out.println("you Are Fail : ");
        }

    }
}
