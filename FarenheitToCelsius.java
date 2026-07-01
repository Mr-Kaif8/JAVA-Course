import java.util.Scanner;
public class FarenheitToCelsius {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println(" Enter Your temp in  farenheit \n");
        float fah = sc.nextFloat();
        float cel=(fah-32)* 5/9;  
        System.out.println(" Your temprature in Celsius" + cel);  
    }
    
}







 