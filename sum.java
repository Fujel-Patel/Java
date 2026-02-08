import java.util.Scanner;

class sum_of_num{
    public int sum(int a, int b){
        int ans = a + b;
        return ans;
    }
}

public class sum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int x, y;
        System.out.print("First value = ");
        x = sc.nextInt();

        System.out.print("second value = ");
        y = sc.nextInt();

        sum_of_num s = new sum_of_num();
        System.out.println("The sum of two number is = " + s.sum(x , y));
    }
}
