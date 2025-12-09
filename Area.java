import java.util.Scanner;

public class Area {
    public static void main(String[]args){
       int r;
       double pi = 3.14;
       String a;
       Scanner nn = new Scanner(System.in);
       System.out.println("Enter area of circle: ");
       r = nn.nextInt();
       System.out.println("Area of circle is: "+pi*r*r);

    }
}
