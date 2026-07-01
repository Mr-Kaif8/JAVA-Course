import java.util.Scanner;
public class LeapYear {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter The Year");
        int year = sc.nextInt();

        if(year %400==0 || (year % 100!=0 && year %4==0 )){
            System.out.println("This year is leap year):");
        }
        else {
            System.out.println(" this is not leap year");
        }
         
    }
}
