import java.util.Scanner;
public class practice {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double a, b ,c, d;
        System.out.print("enter your number a = ");
        a = sc.nextDouble();
        System.out.print("enter your number b = ");
        b = sc.nextDouble();
        System.out.print("enter your number c = ");
        c = sc.nextDouble();
        
        d = (a + b + c)/3;
        System.out.println("Your average is = " + d);
    }
}
