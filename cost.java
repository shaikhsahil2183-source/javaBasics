import java.util.Scanner;

public class cost {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Pencil price:");
        float pencil = sc.nextFloat();

        System.out.println("Pen price:");
        float pen = sc.nextFloat();

        System.out.println("eraser price:");
        float eraser = sc.nextFloat();
        
        System.out.println(pencil + pen + eraser);

       

        float total = pencil + pen + eraser;
        System.out.println("total=" + total);
        

        
        float gst = total * 0.18f;
        System.out.println("gst=" + gst);
        
    }
}