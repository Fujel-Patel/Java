import java.util.Scanner;

public class exercise2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter your number = ");
        int n = sc.nextInt();
        int ans = 0;
        int original_n = n;

        while (n > 0) {
            ans = (ans * 10 + n % 10);
            n = n / 10;
        }

        System.out.println("enter original number = " + original_n);
        System.out.println("Your reverse number is = " + ans);
    }
}
