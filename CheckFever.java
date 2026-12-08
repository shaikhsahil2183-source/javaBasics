import java.util.Scanner;
public class CheckFever {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Temprature");
        float Temp = sc.nextFloat();
        
    if (Temp > 100) {
        System.out.println("You have a fever");


    } else
        {

         System.out.println("You don't have a fever");

        }
    }
}
