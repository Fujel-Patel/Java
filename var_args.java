import java.util.Scanner;

public class var_args {

    static int sum(int a, int ...arr){
        int result = a;

        for(int x: arr){
            result += x;
        }
        return result;
    }

    public static void main(String[] args) {
        System.out.println("Welcome to var_args tutorial");
        System.out.println("The sum of no argument is = " + sum(2));
        System.out.println("The sum of no argument is = " + sum(2 , 5, 6));
        System.out.println("The sum of no argument is = " + sum(2 , 5, 6, 7));
        System.out.println("The sum of no argument is = " + sum(2 , 5, 6, 7, 8));
    } 
}