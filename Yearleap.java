
import java.util.Scanner;
public class Yearleap {
    public static void main(String []args ){
        Scanner sc = new Scanner(System.in);
      
        System.out.println("Enter Year=");
        int year = sc.nextInt();
        if(year % 400 == 0){
            System.out.println("Year Leap");
        }
        else if(year % 100 == 0){
            System.out.println("Not Leap");
        }
        else if(year % 4 == 0){
            System.out.println("Year Leap");
        }
        else{
            System.out.println("Not Leap");
        }
    }
    
}
