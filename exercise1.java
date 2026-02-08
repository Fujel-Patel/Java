import java.util.Scanner;

public class exercise1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int numberOfDigits = 0;
        int original_n = n;
    while(n>0){
        n = n/10;
        numberOfDigits++;
    }
    System.out.println("Number of digits in " + original_n + " = " + numberOfDigits);
    }
}
