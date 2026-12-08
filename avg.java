
import java.util.Scanner;

public class avg {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
     
        System.out.println("Enter first Num:");
        int a = sc.nextInt();

        System.out.println("Enter Secoend Num:");
        int b = sc.nextInt();

        System.out.println("Enter Third Num:");
        int c = sc.nextInt();



        double avg = (a + b + c) / 3.0;
        System.out.println("Average: " + avg);



        

        

    }
    
}
